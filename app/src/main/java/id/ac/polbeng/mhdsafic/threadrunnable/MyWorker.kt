package id.ac.polbeng.mhdsafic.threadrunnable

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class MyWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {

    companion object {
        const val COUNTER = "counter"
        const val PROGRESS = "progress"
        const val MESSAGE = "message"
    }

    override suspend fun doWork(): Result {
        val counter = inputData.getInt(COUNTER, 0)

        Log.d("MyWorker", "Mulai menghitung $counter kali...")

        for (i in 1..counter) {
            Log.d("MyWorker", "Progress ke-$i")

            // Kirim data progress ke observer
            setProgress(workDataOf(PROGRESS to i))

            // Tunda 1 detik antar langkah
            withContext(Dispatchers.IO) {
                delay(1000)
            }
        }

        val outputData = workDataOf(MESSAGE to "Proses selesai tanpa error!")
        return Result.success(outputData)
    }
}
