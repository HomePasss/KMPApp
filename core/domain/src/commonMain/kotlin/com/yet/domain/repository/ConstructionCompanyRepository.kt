package com.yet.domain.repository

import com.yet.domain.model.ConstructionCompany

interface ConstructionCompanyRepository {
    suspend fun getAllCompanies(): Result<List<ConstructionCompany>>
    suspend fun getCompanyById(id: String): Result<ConstructionCompany>
    suspend fun searchCompanies(query: String): Result<List<ConstructionCompany>>
}

