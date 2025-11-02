import com.example.apprecomendaciones.API.RespuestaPeliculas
import retrofit2.http.GET
import retrofit2.http.Query

interface TMDbApiService {
    @GET("movie/popular")
    suspend fun getPeliculasPopulares(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int
    ): RespuestaPeliculas
}

