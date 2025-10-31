package id.ac.polbeng.mhdsafic.threadrunnable

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.work.*
import id.ac.polbeng.mhdsafic.threadrunnable.databinding.ActivityMainBinding

class MainActivityWorker : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var workManager: WorkManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        workManager = WorkManager.getInstance(applicationContext)

        // input data ke Worker
        val inputData = workDataOf(MyWorker.COUNTER to 10)

        // optional: tambahkan syarat
        val constraints = Constraints.Builder()
            .setRequiresBatteryNotLow(true)
            .build()

        val workRequest = OneTimeWorkRequestBuilder<MyWorker>()
            .setInputData(inputData)
            .setConstraints(constraints)
            .build()

        binding.button.setOnClickListener {
            workManager.enqueueUniqueWork(
                "countingWork",
                ExistingWorkPolicy.REPLACE,
                workRequest
            )
        }

        // Observasi hasil
        workManager.getWorkInfoByIdLiveData(workRequest.id)
            .observe(this, Observer { info ->
                if (info != null) {
                    val progress = info.progress.getInt(MyWorker.PROGRESS, 0)
                    binding.textView.text = "Progress: $progress"

                    if (info.state.isFinished) {
                        val message = info.outputData.getString(MyWorker.MESSAGE)
                        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                    }
                }
            })
    }
}
