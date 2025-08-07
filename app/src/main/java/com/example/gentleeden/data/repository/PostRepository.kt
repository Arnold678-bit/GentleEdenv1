package com.example.gentleeden.data.repository

import com.example.gentleeden.data.models.Post
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.storage.UploadStatus
import io.github.jan.supabase.storage.storage
import io.github.jan.supabase.storage.uploadAsFlow


class PostRepository: PostService {    val supabase = createSupabaseClient(
    supabaseUrl = "https://xyzcompany.supabase.co",
    supabaseKey = "public-anon-key"
) {
    install(Auth)
    install(Postgrest)
    install(Storage)
    //install other modules
}

    override suspend fun createPost(post: Post): Post {
        return  supabase.from("post").insert(post) {
            select()
        }.decodeSingle<Post>()
    }

    override suspend fun getAllPost(): List<Post> {
        return supabase.from("post").select().decodeList()
    }

    override suspend fun updatePost(place: Post): Post {
        TODO("Not yet implemented")
    }

    override suspend fun insertImage(
        fileName: String,
        fileBytes: ByteArray
    ): String? {
        val bucket = supabase.storage.from("gentleeden2")
        var uploadedUrl: String? = null

        bucket.uploadAsFlow(fileName, fileBytes).collect { status ->
            when (status) {
                is UploadStatus.Progress -> {
                    val percent = status.totalBytesSend.toFloat() / status.contentLength * 100
                    println("Progress: $percent%")
                }
                is UploadStatus.Success -> {
                    println("Upload successful!")
                    uploadedUrl = bucket.publicUrl(fileName)
                }
            }
        }
        return uploadedUrl
    }


    override suspend fun deletePost(id: Int) {
        TODO("Not yet implemented")
    }

}


