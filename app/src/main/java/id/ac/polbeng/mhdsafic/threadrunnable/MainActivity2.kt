package id.ac.polbeng.mhdsafic.threadrunnable

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import id.ac.polbeng.mhdsafic.threadrunnable.databinding.ActivityMainBinding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            Thread {
                for (i in 1..20) {
                    runOnUiThread {
                        binding.textView.text = i.toString()
                    }
                    Thread.sleep(2000)
                    println("i: $i")
                }
            }.start()
        }
    }
}
