package example.backgroundtask

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class MyWorker(context: Context, params: WorkerParameters) :
    Worker(context, params) {

    override fun doWork(): Result {

        try {
            // Simulate API call
            Thread.sleep(3000)

            // Send success message
            return Result.success()

        } catch (e: Exception) {
            return Result.failure()
        }
    }
}