package org.delcom.pam_p4_ifs18005.module

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.delcom.pam_p4_ifs18005.network.sword.service.ISwordAppContainer
import org.delcom.pam_p4_ifs18005.network.sword.service.ISwordRepository
import org.delcom.pam_p4_ifs18005.network.sword.service.SwordAppContainer
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SwordModule {

    @Singleton
    @Provides
    fun provideSwordContainer(): ISwordAppContainer {
        return SwordAppContainer()
    }

    @Singleton
    @Provides
    fun provideSwordRepository(
        container: ISwordAppContainer
    ): ISwordRepository {
        return container.swordRepository
    }
}