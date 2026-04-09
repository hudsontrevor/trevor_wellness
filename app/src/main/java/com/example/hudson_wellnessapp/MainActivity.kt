package com.example.hudson_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    private var myInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


//        code comes here

//        initialize mobile adds
        MobileAds.initialize(applicationContext)
        //call function to load interstitial ad
        loadInterstitialAd()
        // variable for he iew to show adds
        val adView : AdView = findViewById<AdView>(R.id.adview)
        // variable to store received ad from admob servers
        val adRequest = AdRequest.Builder().build()

        //show add in ui
        adView.loadAd(adRequest)







        val meditation_btn : Button = findViewById(R.id.meditation)
        val healthy_recipes_btn : Button = findViewById(R.id.healthy_recipes)
        val nutrition_advice_btn : Button = findViewById(R.id.nutrition_advice)
        val contact_us_btn : Button = findViewById(R.id.contactus)
        val sign_up_btn : Button = findViewById(R.id.signup)
        val sign_in_btn : Button = findViewById(R.id.signin)
        val our_services_btn : Button = findViewById(R.id.services)
        val start_exercise_btn : Button = findViewById(R.id.start_exercise)
        val weekly_goals_btn : Button = findViewById(R.id.weekly_goals)
        val check_progres_btn : Button = findViewById(R.id.check_progress)
        val daily_motivation_btn : Button = findViewById(R.id.daily_motivation)
        val hydrationAlertBtn : Button = findViewById(R.id.hydration_alert)

//        hydrationAlertBtn.setOnClickListener {
//            val intent = Intent ( applicationContext, HydrationAlertActivty :: class.java)
//            startActivity((intent))
//        }

        daily_motivation_btn.setOnClickListener {
            val intent = Intent ( applicationContext , DailyMotivationActivity :: class.java)
            startActivity(intent)
        }


        check_progres_btn.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgressActivity :: class.java)
            startActivity((intent))

        }


        weekly_goals_btn.setOnClickListener {
            val intent = Intent(applicationContext , WeeklyGoalsActivity :: class.java)
            startActivity(intent)
        }

        start_exercise_btn.setOnClickListener {
            var intent = Intent ( applicationContext , StartExerciseActivity ::class.java)
            startActivity((intent))
        }

        sign_in_btn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity :: class.java)
            startActivity(intent)
        }

        healthy_recipes_btn.setOnClickListener { val intent = Intent(applicationContext,
            HealthyRecipesActivity::class.java)
            startActivity(intent)
            //show the intestitial ad
            showInterstitialAd()
        }
        sign_up_btn.setOnClickListener { val intent = Intent(applicationContext, SignUpActivity ::class.java)
        startActivity(intent)}

        nutrition_advice_btn.setOnClickListener { val intent = Intent(applicationContext,
            NutritionAdviceActivity::class.java
        )
        startActivity(intent)
        showInterstitialAd()
        }

        contact_us_btn.setOnClickListener { val intent = Intent(applicationContext,
            ContactUsActivity ::class.java)
        startActivity(intent)}

        our_services_btn.setOnClickListener {
            val intent = Intent(applicationContext, OurServicesActivity :: class.java)
            startActivity(intent)
        }
        meditation_btn.setOnClickListener {
            val nyama  = Intent(applicationContext, MeditationActivity :: class.java)
            startActivity((nyama))
        }
        
    }

    // Load interstitial ad
    fun loadInterstitialAd (){
        //request ad from admob servers
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object: InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInterstitialAd = ad

                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    myInterstitialAd=null

                }
            }
        )
    }

    fun showInterstitialAd(){
        if (myInterstitialAd!= null){
            myInterstitialAd?.show(this)
        }
        else{
            Toast.makeText(this,"Add failed to load", Toast.LENGTH_SHORT).show()
        }
    }





}