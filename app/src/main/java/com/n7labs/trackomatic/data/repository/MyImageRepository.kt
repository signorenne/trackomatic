package com.n7labs.trackomatic.data.repository

import android.util.Log
import com.google.firebase.storage.FirebaseStorage
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.repository.ImageAddResponse
import com.n7labs.trackomatic.domain.repository.ImageRemoveResponse
import com.n7labs.trackomatic.domain.repository.ImageRepository
import kotlinx.coroutines.tasks.await
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MyImageRepository @Inject constructor(
    private val storage: FirebaseStorage,
) : ImageRepository {
    override suspend fun addImageToFirebaseStorage(data: ByteArray): ImageAddResponse {
        return try {
            val downloadUrl = storage.reference.child("images/${UUID.randomUUID()}")
                .putBytes(data).await()
                .storage.downloadUrl.await()
            Response.Success(downloadUrl)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override suspend fun removeImageFromFirebaseStorage(uri: String): ImageRemoveResponse {
        return try {
            Log.d("GAGA1", "HERE1")
            storage.getReferenceFromUrl(uri).delete().await()
            Log.d("GAGA1", "HERE2")
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }
}