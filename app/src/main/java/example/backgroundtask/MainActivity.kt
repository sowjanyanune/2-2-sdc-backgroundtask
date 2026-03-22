package example.backgroundtask

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.work.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn = findViewById<Button>(R.id.startWork)
        val statusText = findViewById<TextView>(R.id.statusText)

        btn.setOnClickListener {

            statusText.text = "Status: Starting..."

            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            val workRequest = OneTimeWorkRequestBuilder<MyWorker>()
                .setConstraints(constraints)
                .build()

            val workManager = WorkManager.getInstance(this)
            workManager.enqueue(workRequest)

            // Observe status
            workManager.getWorkInfoByIdLiveData(workRequest.id)
                .observe(this, Observer { workInfo ->

                    if (workInfo != null) {
                        when (workInfo.state) {
                            WorkInfo.State.RUNNING -> {
                                statusText.text = "Status: Running..."
                            }
                            WorkInfo.State.SUCCEEDED -> {
                                statusText.text = "Status: Completed ✅"
                            }
                            WorkInfo.State.FAILED -> {
                                statusText.text = "Status: Failed ❌"
                            }
                            else -> {}
                        }
                    }
                })
        }
    }
}