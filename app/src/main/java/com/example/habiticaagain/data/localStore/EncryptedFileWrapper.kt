package com.example.habiticaagain.data.localStore

import android.app.Application
import android.security.KeyStoreException
import androidx.security.crypto.EncryptedFile
import androidx.security.crypto.MasterKey
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.security.GeneralSecurityException
import javax.inject.Inject
import javax.inject.Singleton

interface EncryptedFileWrapper {

    fun readEncryptedUnsafe(): String?
    fun writeEncryptedUnsafe(value: String)
    fun clear(): Boolean

    @Singleton
    class Base @Inject constructor(
        app : Application
        //   private val sessionStatHelper: SessionStatHelper
    ) : EncryptedFileWrapper {

        private val  fileName: String ="text.txt"

        private val lock = Any()

        private val encryptedFileLink by lazy(mode = LazyThreadSafetyMode.NONE) {
            File(app.filesDir, "encrypted_$fileName")
        }

        private val masterKey = MasterKey
            .Builder(app)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        private val encryptedFile: EncryptedFile by lazy(mode = LazyThreadSafetyMode.NONE) {
            try {
                EncryptedFile.Builder(
                    app,
                    encryptedFileLink,
                    masterKey,
                    EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB
                ).build()
            } catch (th: Throwable) {
                //   L.e(th, "create_encrypted_file")
                //     sessionStatHelper.sendError(mapOf("action" to "create_encrypted_file", "stacktrace" to th.stackTraceToString()))
                throw th
            }
        }

        @Throws(GeneralSecurityException::class, IOException::class, KeyStoreException::class)
        override fun writeEncryptedUnsafe(value: String) = synchronized(lock) {
            if (encryptedFileLink.exists()) {
                encryptedFileLink.delete()
            }

            val bytes = value.toByteArray(StandardCharsets.UTF_8)
            encryptedFile.openFileOutput().use {
                it.write(bytes)
                it.flush()
            }
        }

        @Throws(GeneralSecurityException::class, IOException::class, KeyStoreException::class)
        override fun readEncryptedUnsafe(): String? = synchronized(lock) { // blocking reading
            if (!encryptedFileLink.exists()) {
                return null
            }

            if (encryptedFileLink.length() == 0L) {
                encryptedFileLink.delete()
                return null
            }

            val byteArrayOutputStream = ByteArrayOutputStream()
            var nextByte: Int
            encryptedFile.openFileInput().use { encryptedStream ->
                nextByte = encryptedStream.read()
                while (nextByte != -1) {
                    byteArrayOutputStream.write(nextByte)
                    nextByte = encryptedStream.read()
                }
            }

            return byteArrayOutputStream.use { String(it.toByteArray(), StandardCharsets.UTF_8) }
        }

        @Throws(SecurityException::class)
        override fun clear(): Boolean = synchronized(lock) {
            encryptedFileLink.delete()
        }
    }
}