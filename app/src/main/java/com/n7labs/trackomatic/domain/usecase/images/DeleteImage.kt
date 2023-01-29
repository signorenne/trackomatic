package com.n7labs.trackomatic.domain.usecase.images

import android.net.Uri
import com.n7labs.trackomatic.data.repository.MyImageRepository
import javax.inject.Inject

class DeleteImage @Inject constructor(
    private val imageRepository: MyImageRepository
) {
    suspend operator fun invoke(uri: String) = imageRepository.removeImageFromFirebaseStorage(uri)
}