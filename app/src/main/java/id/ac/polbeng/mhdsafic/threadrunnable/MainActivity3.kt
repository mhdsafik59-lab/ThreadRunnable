package id.ac.polbeng.mhdsafic.threadrunnable

import android.annotation.SuppressLint
import android.os.*
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.mhdsafic.threadrunnable.databinding.ActivityMainBinding
import android.util.Log

class MainActivity3 : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var mHandler: Handler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi Handler dengan Looper utama (UI thread)
        mHandler = MyHandler(Looper.getMainLooper())

        binding.button.setOnClickListener {
            Thread {
                for (i in 1..20) {
                    val msg = Message.obtain()
                    val bundle = Bundle()
                    bundle.putString("counter", i.toString())
                    msg.data = bundle
                    mHandler.sendMessage(msg)

                    Log.d("ThreadExample", "Mengirim pesan ke Handler: $i")
                    Thread.sleep(2000)
                }
            }.start()
        }
    }

    @SuppressLint("HandlerLeak")
    inner class MyHandler(looper: Looper) : Handler(looper) {
        override fun handleMessage(msg: Message) {
            val counterValue = msg.data?.getString("counter")
            binding.textView.text = counterValue
            Log.d("ThreadExample", "UI diperbarui: $counterValue")
        }
    }
}
