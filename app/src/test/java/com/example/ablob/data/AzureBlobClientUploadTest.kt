package com.example.ablob.data

import java.io.File
import java.io.IOException
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.*
import org.junit.Test

class AzureBlobClientUploadTest {
    private fun upload(responseCode: Int) = runBlocking {
        val http = OkHttpClient.Builder().addInterceptor { chain ->
            val request = chain.request()
            assertEquals("PUT", request.method)
            assertEquals("*", request.header("If-None-Match"))
            assertEquals("/files/report.txt", request.url.encodedPath)
            Response.Builder().request(request).protocol(Protocol.HTTP_1_1)
                .code(responseCode).message("Test response").body("".toResponseBody()).build()
        }.build()
        val storage = AzureBlobClient(httpClient = http)
        storage.updateConfig(StorageConfig(accountName = "example", containerName = "files"))
        val file = File.createTempFile("upload-test", ".txt")
        try {
            file.writeText("new contents")
            storage.uploadBlob("report.txt", file, "text/plain")
        } finally {
            file.delete()
        }
    }

    @Test fun newFileIsUploadedConditionally() { upload(201) }

    @Test fun existingFileIsReportedAsSkipped() {
        assertThrows(BlobAlreadyExistsException::class.java) { upload(412) }
    }

    @Test fun permissionFailureIsNotReportedAsSkipped() {
        val error = assertThrows(IOException::class.java) { upload(403) }
        assertFalse(error is BlobAlreadyExistsException)
    }
}
