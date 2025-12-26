package com.example.habiticaagain.application.di

import com.example.habiticaagain.data.cashingRepository.CashingRepository
import com.example.habiticaagain.data.cashingRepository.CashingRepositoryImpl
import com.example.habiticaagain.data.dataremote.apiclient.AuthorizedApiClient
import com.example.habiticaagain.data.dataremote.apiclient.AuthorizedApiClientImpl
import com.example.habiticaagain.data.dataremote.apiclient.LoginApiClientImpl
import com.example.habiticaagain.data.dataremote.apiclient.LoginApiClient
import com.example.habiticaagain.data.dataremote.apiclient.NotificationsManager
import com.example.habiticaagain.data.dataremote.apiclient.NotificationsManagerImpl
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.data.localStore.EncryptedFileWrapper
import com.example.habiticaagain.presentation.authorizedArea.equipment.EqRepositoryImpl
import com.example.habiticaagain.presentation.authorizedArea.equipment.EquipmentRepository
import com.example.habiticaagain.presentation.authorizedArea.petsmounts.PetsMountsRepository
import com.example.habiticaagain.presentation.authorizedArea.petsmounts.PetsMountsRepositoryImpl
import com.example.habiticaagain.presentation.authorizedArea.skills.SkillRepository
import com.example.habiticaagain.presentation.authorizedArea.skills.SkillRepositoryImpl
import com.example.habiticaagain.presentation.authorizedArea.stats.StatsRepository
import com.example.habiticaagain.presentation.authorizedArea.stats.StatsRepositoryImpl
import com.example.habiticaagain.presentation.loginscreen.repository.LoginRepository
import com.example.habiticaagain.presentation.loginscreen.repository.LoginRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class BindsAll {
    @Binds
    abstract fun bindLoginRe(
        loginRepositoryImpl: LoginRepositoryImpl
    ): LoginRepository

    @Binds
    abstract fun bindEncryptedFile(
        bs: EncryptedFileWrapper.Base
    ): EncryptedFileWrapper

    @Binds
    abstract fun bindDataStore(
        impl: DataStoreWrapper.BaseD
    ): DataStoreWrapper

    @Binds
    abstract fun bindApiClient(
        impl: LoginApiClientImpl
    ): LoginApiClient

    @Binds
    abstract fun bindApiClient2(
        impl: AuthorizedApiClientImpl
    ): AuthorizedApiClient

    @Binds
    abstract fun bindNotif(
        impl: NotificationsManagerImpl
    ): NotificationsManager

    @Binds
    abstract fun bindSkills(
        impl: SkillRepositoryImpl
    ): SkillRepository

    @Binds
    abstract fun bindStats(
        imp: StatsRepositoryImpl
    ): StatsRepository

    @Binds
    abstract fun bindCashing(
        imp: CashingRepositoryImpl
    ): CashingRepository

    @Binds
    abstract fun bindPetsMounts(
        imp: PetsMountsRepositoryImpl
    ): PetsMountsRepository

    @Binds
    abstract fun bindEquipRep(
        imp: EqRepositoryImpl
    ): EquipmentRepository
}
