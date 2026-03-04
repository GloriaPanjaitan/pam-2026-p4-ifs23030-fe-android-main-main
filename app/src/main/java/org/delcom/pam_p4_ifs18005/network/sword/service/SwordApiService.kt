package org.delcom.pam_p4_ifs18005.network.sword.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs18005.network.data.ResponseMessage
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSword
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwordAdd
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwords
import retrofit2.http.*

interface SwordApiService {

    // ==============================
    // GET ALL
    // ==============================
    @GET("swords")
    suspend fun getAllSwords(
        @Query("search") search: String? = null
    ): ResponseMessage<ResponseSwords?>

    // ==============================
    // POST
    // ==============================
    @Multipart
    @POST("swords")
    suspend fun postSword(
        @Part("nama") nama: RequestBody,
        @Part("asal") asal: RequestBody,
        @Part("jenis") jenis: RequestBody,
        @Part("panjang") panjang: RequestBody,
        @Part("berat") berat: RequestBody,
        @Part("bahan") bahan: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("keunikan") keunikan: RequestBody,
        @Part file: MultipartBody.Part
    ): ResponseMessage<ResponseSwordAdd?>

    // ==============================
    // GET BY ID
    // ==============================
    @GET("swords/{swordId}")
    suspend fun getSwordById(
        @Path("swordId") swordId: String
    ): ResponseMessage<ResponseSword?>

    // ==============================
    // PUT
    // ==============================
    @Multipart
    @PUT("swords/{swordId}")
    suspend fun putSword(
        @Path("swordId") swordId: String,
        @Part("nama") nama: RequestBody,
        @Part("asal") asal: RequestBody,
        @Part("jenis") jenis: RequestBody,
        @Part("panjang") panjang: RequestBody,
        @Part("berat") berat: RequestBody,
        @Part("bahan") bahan: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("keunikan") keunikan: RequestBody,
        @Part file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    // ==============================
    // DELETE
    // ==============================
    @DELETE("swords/{swordId}")
    suspend fun deleteSword(
        @Path("swordId") swordId: String
    ): ResponseMessage<String?>
}