package com.ipekozsasilar.kennycatchplay

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ipekozsasilar.kennycatchplay.databinding.ActivityMainBinding
import kotlin.random.Random

//bu uygulama 9 tane gorsel konularak ornegın bırını gorunur bırını gorunmez yaparak da yapılabılır
//Runnable devamlı calıstırmayı sagladıgı ıcın dırekt resımın bırı gozuksun bırı gozukmesın ıslemını
//sureklı yapmak ıcın bu yapıyı kullanabılırdık bu durumda runnable kullanırdık
class MainActivity : AppCompatActivity() {

    //defines
    var score=0
    var isAnimation=true
    private lateinit var binding: ActivityMainBinding
    //oncreate
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //settings binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.imageId)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //start animation
        startAnimation()
        //count timer
        object: CountDownTimer(10000,1000){
            override fun onFinish() {
                finishTimer()

            }

            override fun onTick(millisUntilFinished: Long) {
                binding.textView.text="suren ${millisUntilFinished/1000}"



            }

        }.start()



    }

    fun finishTimer(){
        isAnimation=false
        binding.imageId.clearAnimation()
        var alert=AlertDialog.Builder(this@MainActivity)
        alert.setTitle("oyunu tekrar etmek kıstermısınız")
        alert.setCancelable(false)
        alert.setPositiveButton("yes",object: DialogInterface.OnClickListener{
            override fun onClick(dialog: DialogInterface?, which: Int) {
                var intent = Intent(this@MainActivity, MainActivity::class.java)
                startActivity(intent)
                finish()

            }

        })

        alert.setNegativeButton("no",object: DialogInterface.OnClickListener{
            override fun onClick(dialog: DialogInterface?, which: Int) {
                finish()

            }

        })



        alert.show()
    }


    fun imageClick(view: View){
        score+=1
        binding.textView2.text="skor ${score}"

    }



    fun startAnimation() {
        // ConstraintLayout genişliği ve yüksekliğini al
        val parentWidth = (binding.imageId.parent as View).width
        val parentHeight = (binding.imageId.parent as View).height

        // ImageView boyutunu da hesaba kat (taşmasın diye)
        val maxX = parentWidth - binding.imageId.width
        val maxY = parentHeight - binding.imageId.height

        // Rastgele X ve Y seç
        val randomX = Random.nextInt(0, if (maxX > 0) maxX else 1).toFloat()
        val randomY = Random.nextInt(0, if (maxY > 0) maxY else 1).toFloat()

        // Animasyon başlat
        binding.imageId.animate()
            .x(randomX)
            .y(randomY)
            .setDuration(700) // daha hızlı/akıcı olması için 0.7 sn
            .withEndAction {
                if (isAnimation==true){
                    startAnimation() // tekrar çağır
                }
            }
            .start()
    }
}