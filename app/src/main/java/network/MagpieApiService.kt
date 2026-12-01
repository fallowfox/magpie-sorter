package network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import com.example.magpiesorter.model.Collection

interface MagpieApiService {

    // GET /collections/<userName>.json
    @GET("collections/{userName}.json")
    suspend fun getUserCollections(
        @Path("userName") userName: String
    ): List<Collection>?

    // PUT /<userName>.json
    @PUT("collections/{userName}.json")
    suspend fun saveUserCollections(
        @Path("userName") userName: String,
        @Body collections: List<Collection>
    ): List<Collection>?
}