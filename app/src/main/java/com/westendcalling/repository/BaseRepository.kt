package com.westendcalling.repository


import com.chirp.network.Output
import com.westendcalling.models.CommonResModel
import org.json.JSONObject
import retrofit2.Response

open class BaseRepository {

    suspend fun <T : Any> safeApiCall(call: suspend () -> Response<T>): CommonResModel<T> {

        val result = apiOutput(call)

        var output: CommonResModel<T>? = null

        output = when (result) {
            is Output.Success -> CommonResModel(result.output,result.statusCode,null)
            is Output.Error -> CommonResModel(null,result.statusCode, result.errorMessage)


        }
        return output


    }


    private suspend fun <T : Any> apiOutput(
        call: suspend () -> Response<T>,
    ): Output<T> {
        val response = call.invoke()
        return if (response.isSuccessful)
            Output.Success(response.body()!!,response.code())
        else{
            val errorBody = JSONObject(response.errorBody()!!.charStream().readText())

            Output.Error(response.code(),errorBody.optString("error"))
        }

        // Output.Error(response.body())

    }

}