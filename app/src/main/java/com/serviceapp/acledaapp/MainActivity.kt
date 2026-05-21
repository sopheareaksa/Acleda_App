package com.serviceapp.acledaapp

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Make the status bar transparent so the blue background shows through
        window.statusBarColor = android.graphics.Color.TRANSPARENT

        setupHeaderClicks()
        setupProfileClicks()
        setupActionButtons()
        setupGridMenu()
        setupServiceSection()
        setupBottomNavigation()
    }

    private fun setupHeaderClicks() {
        findViewById<android.widget.ImageView>(R.id.imgNotification).setOnClickListener {
            Toast.makeText(this, "Notifications clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.widget.ImageView>(R.id.imgSettings).setOnClickListener {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupProfileClicks() {
        findViewById<MaterialCardView>(R.id.cardProfile).setOnClickListener {
            Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupActionButtons() {
        // Payments button (first child of actionButtonsContainer)
        val actionContainer = findViewById<LinearLayout>(R.id.actionButtonsContainer)
        val paymentsCard = actionContainer.getChildAt(0) as MaterialCardView
        paymentsCard.setOnClickListener {
            Toast.makeText(this, "Payments clicked", Toast.LENGTH_SHORT).show()
        }

        // Mobile Top-Up button (second child)
        val topUpCard = actionContainer.getChildAt(1) as MaterialCardView
        topUpCard.setOnClickListener {
            Toast.makeText(this, "Mobile Top-Up clicked", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupGridMenu() {
        val gridMenu = findViewById<android.widget.GridLayout>(R.id.gridMenu)
        val labels = listOf("Pay-Me", "Scan QR", "Transfer", "Deposit", "Loans", "Quick Cash")

        for (i in 0 until gridMenu.childCount) {
            val card = gridMenu.getChildAt(i) as MaterialCardView
            val label = labels[i]
            card.setOnClickListener {
                Toast.makeText(this, "$label clicked", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupServiceSection() {
        val cardService = findViewById<MaterialCardView>(R.id.cardService)
        val horizontalScroll = cardService.getChildAt(0) as android.widget.HorizontalScrollView
        val linearLayout = horizontalScroll.getChildAt(0) as LinearLayout

        val labels = listOf("INVA", "Metfone", "VET", "Smart", "Starbuck")
        for (i in 0 until linearLayout.childCount) {
            val item = linearLayout.getChildAt(i) as LinearLayout
            val label = labels[i]
            item.setOnClickListener {
                Toast.makeText(this, "$label clicked", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<LinearLayout>(R.id.bottomNavigation)
        val labels = listOf("Home", "Favorite", "Notification", "Menu")

        for (i in 0 until bottomNav.childCount) {
            val item = bottomNav.getChildAt(i) as LinearLayout
            val label = labels[i]
            item.setOnClickListener {
                Toast.makeText(this, "$label selected", Toast.LENGTH_SHORT).show()
                highlightBottomNavItem(bottomNav, i)
            }
        }
    }

    private fun highlightBottomNavItem(bottomNav: LinearLayout, selectedIndex: Int) {
        for (i in 0 until bottomNav.childCount) {
            val item = bottomNav.getChildAt(i) as LinearLayout
            val imageView = item.getChildAt(0) as android.widget.ImageView
            val textView = item.getChildAt(1) as android.widget.TextView

            if (i == selectedIndex) {
                imageView.setColorFilter(getColor(android.R.color.white))
                textView.setTextColor(getColor(android.R.color.white))
                textView.setTypeface(null, android.graphics.Typeface.BOLD)
            } else {
                imageView.setColorFilter(android.graphics.Color.parseColor("#B0BEC5"))
                textView.setTextColor(android.graphics.Color.parseColor("#B0BEC5"))
                textView.setTypeface(null, android.graphics.Typeface.NORMAL)
            }
        }
    }
}
