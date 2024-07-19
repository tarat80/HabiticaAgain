package com.example.habiticaagain.data.dataremote

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.UnsupportedEncodingException
import java.security.GeneralSecurityException
import java.security.InvalidAlgorithmParameterException
import java.security.Key
import java.security.KeyStore
import java.security.KeyStoreException
import java.security.NoSuchAlgorithmException
import java.security.NoSuchProviderException
import java.security.SecureRandom
import java.security.UnrecoverableKeyException
import javax.crypto.BadPaddingException
import javax.crypto.Cipher
import javax.crypto.CipherInputStream
import javax.crypto.CipherOutputStream
import javax.crypto.IllegalBlockSizeException
import javax.crypto.KeyGenerator
import javax.crypto.NoSuchPaddingException
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec
import javax.security.cert.CertificateException
import kotlin.io.encoding.ExperimentalEncodingApi

// https://stackoverflow.com/a/42716982
class KeyHelper
@Throws(
    NoSuchPaddingException::class,
    NoSuchProviderException::class,
    NoSuchAlgorithmException::class,
    InvalidAlgorithmParameterException::class,
    KeyStoreException::class,
    CertificateException::class,
    IOException::class
)
constructor(ctx: Context, var keyStore: KeyStore?) {

    val c: Cipher = Cipher.getInstance(AES_MODE_M)

    val aesKeyFromKS: Key?
        @Throws(
            NoSuchProviderException::class,
            NoSuchAlgorithmException::class,
            InvalidAlgorithmParameterException::class,
            KeyStoreException::class,
            CertificateException::class,
            IOException::class,
            UnrecoverableKeyException::class
        )
        get() {
            return keyStore?.getKey(KEY_ALIAS, null) as? SecretKey
        }

    val publicIV = getRandomIV()

    init {
        this.generateEncryptKey(ctx)


    }

    @Throws(
        NoSuchProviderException::class,
        NoSuchAlgorithmException::class,
        InvalidAlgorithmParameterException::class,
        KeyStoreException::class,
        CertificateException::class,
        IOException::class
    )
    private fun generateEncryptKey(ctx: Context) {
        keyStore?.load(null)

        if (keyStore?.containsAlias(KEY_ALIAS) == false) {
            val keyGenerator =
                KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, ANDROID_KEY_STORE)
            keyGenerator.init(
                KeyGenParameterSpec.Builder(
                    KEY_ALIAS,
                    KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT,
                )
                    .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                    .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                    .setRandomizedEncryptionRequired(false)
                    .build(),
            )
            keyGenerator.generateKey()
        }
    }


    @Throws(
        NoSuchAlgorithmException::class,
        NoSuchPaddingException::class,
        NoSuchProviderException::class,
        BadPaddingException::class,
        IllegalBlockSizeException::class,
        UnsupportedEncodingException::class
    )
    fun encrypt(input: String): String {
        try {
            c.init(
                Cipher.ENCRYPT_MODE,
                aesKeyFromKS,
                GCMParameterSpec(128, Base64.decode(publicIV, Base64.DEFAULT))
            )
        } catch (e: Exception) {
            //      HLogger.logException("KeyHelper", "Error en/decrypting", e)
        }
        val encodedBytes = c.doFinal(input.toByteArray(charset("UTF-8")))
        return Base64.encodeToString(encodedBytes, Base64.DEFAULT)
    }

    @Throws(
        NoSuchAlgorithmException::class,
        NoSuchPaddingException::class,
        NoSuchProviderException::class,
        BadPaddingException::class,
        IllegalBlockSizeException::class,
        UnsupportedEncodingException::class
    )
    fun decrypt(encrypted: String): String? {
        try {
            c.init(
                Cipher.DECRYPT_MODE,
                aesKeyFromKS,
                GCMParameterSpec(128, Base64.decode(publicIV, Base64.DEFAULT))
            )
        } catch (e: Exception) {
            return "null"
            //      HLogger.logException("KeyHelper", "Error en/decrypting", e)
        }

        return try {
            val temp0 =Base64.decode(
                encrypted.toByteArray(charset("UTF-8")), Base64.DEFAULT
            )
            val temp = c.doFinal(temp0)
            String(temp)
        } catch (error: IllegalArgumentException) {
            "IllegalArgumentException"
        } catch (e: GeneralSecurityException) {
            "GeneralSecurityException"
        } catch (e: IllegalStateException) {
            "IllegalStateException"
        }
    }


    fun getRandomIV(): String {
        val random = SecureRandom()
        val generated = random.generateSeed(12)
        val publicIV = Base64.encodeToString(generated, Base64.DEFAULT)
        return publicIV
    }

    companion object {
        private const val RSA_MODE = "RSA/ECB/PKCS1Padding"
        private const val AES_MODE_M = "AES/GCM/NoPadding"

        private const val KEY_ALIAS = "KEY"
        private const val ANDROID_KEY_STORE = "AndroidKeyStore"
        const val ENCRYPTED_KEY = "ENCRYPTED_KEY"
        const val PUBLIC_IV = "PUBLIC_IV"
        private var keyHelper: KeyHelper? = null

        fun getInstance(
            ctx: Context,

            keyStore: KeyStore,
        ): KeyHelper? {
            if (keyHelper == null) {
                try {
                    keyHelper = KeyHelper(ctx, keyStore)
                } catch (e: NoSuchPaddingException) {
                    //        HLogger.logException("KeyHelper", "Error initializing", e)
                } catch (e: NoSuchProviderException) {
                    //      HLogger.logException("KeyHelper", "Error initializing", e)
                } catch (e: NoSuchAlgorithmException) {
                    //       HLogger.logException("KeyHelper", "Error initializing", e)
                } catch (e: InvalidAlgorithmParameterException) {
                    //       HLogger.logException("KeyHelper", "Error initializing", e)
                } catch (e: KeyStoreException) {
                    //      HLogger.logException("KeyHelper", "Error initializing", e)
                } catch (e: CertificateException) {
                    //       HLogger.logException("KeyHelper", "Error initializing", e)
                } catch (e: IOException) {
                    //      HLogger.logException("KeyHelper", "Error initializing", e)
                }
            }
            return keyHelper
        }
    }
}
