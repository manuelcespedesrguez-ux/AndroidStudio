package com.example.b23fragmentmanager

import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), MasterFragment.OnMasterSelectedListener {

    private var mDualPane = false
    private var masterFragment: MasterFragment? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val frameLayout: FrameLayout? = findViewById(R.id.frameLayout)

        if (frameLayout != null) {
            // Modo portrait
            mDualPane = false

            val existingMaster = supportFragmentManager.findFragmentByTag("MASTER") as MasterFragment?
            masterFragment = existingMaster ?: MasterFragment()

            val transaction = supportFragmentManager.beginTransaction()
            if (existingMaster == null) {
                transaction.add(R.id.frameLayout, masterFragment!!, "MASTER")
            }

            val detailFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail) as DetailFragment?
            if (detailFragment != null) {
                transaction.remove(detailFragment)
            }
            transaction.commit()
        } else {
        // Modo landscape
        mDualPane = true
        masterFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutMaster) as? MasterFragment
            ?: MasterFragment().also {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.frameLayoutMaster, it, "MASTER")
                    .commit()
            }

        var detailFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail) as? DetailFragment
        if (detailFragment == null) {
            detailFragment = DetailFragment()
            supportFragmentManager.beginTransaction()
                .replace(R.id.frameLayoutDetail, detailFragment, "DETAIL")
                .commit()
        }
    }

        masterFragment?.setOnMasterSelectedListener(this)
    }

    override fun onItemSelected(position: Int) {
        val parrafos = Shakespeare.DIALOGUE.getOrNull(position)
        if (parrafos.isNullOrEmpty()) {
            showObraDetails("TITLE NOT FOUND")
        } else {
            showObraDetails(parrafos)
        }
    }

    private fun showObraDetails(parrafos: String?) {
        if (mDualPane) {
            val detailFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail) as? DetailFragment
            detailFragment?.showSelectedObra(parrafos)
        } else {
            val detailFragment = DetailFragment().apply {
                arguments = Bundle().apply {
                    putString(DetailFragment.KEY_OBRA_NAME, parrafos)
                }
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.frameLayout, detailFragment)
                .addToBackStack(null)
                .commit()
        }
    }
}