package com.reto.tecnico.characterdetail.infrastructure.repository.remote

import com.reto.tecnico.characterdetail.domain.entities.CharacterDetailUi
import com.reto.tecnico.characterdetail.domain.repository.CharacterDetailRepository
import com.reto.tecnico.characterdetail.infrastructure.repository.CharacterDetailService
import com.reto.tecnico.networking.util.executeApiService
import com.reto.tecnico.domain.Result

class CharacterDetailRemote(private val apiService: CharacterDetailService) :
    CharacterDetailRepository {
    override suspend fun getCharacterInfo(id: String): Result<CharacterDetailUi> {
        return executeApiService(
            api = { apiService.getCharacterDetail(id.toInt()) },
            transformInfrastructureToDomain = {
                CharacterDetailUi(
                    id = it.id.orEmpty(),
                    name = it.name.orEmpty(),
                    species = it.species.orEmpty(),
                    gender = it.gender.orEmpty(),
                    image = it.image.orEmpty()
                ) }
        )
    }


}