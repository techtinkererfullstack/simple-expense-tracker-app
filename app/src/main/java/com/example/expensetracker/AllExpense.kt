package com.example.expensetracker

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.databinding.ActivityAllExpenseBinding

class AllExpense : AppCompatActivity() {
    private lateinit var binding: ActivityAllExpenseBinding

    private lateinit var db: AppDatabase
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAllExpenseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, NewExpense::class.java))
        }
        db = AppDatabase.getDatabase(this)
        loadData()

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {

        val list = db.expenseDao().getAllExpenses()

        val adapter = ExpenseAdapter(
            list,

            onEdit = { expense->
                val intent = Intent(this@AllExpense, NewExpense::class.java)

                intent.putExtra("id",expense.id)
                intent.putExtra("date",expense.date)
                intent.putExtra("expenseCategory",expense.expenseCategory)
                intent.putExtra("expenseDetails",expense.expenseDetails)
                intent.putExtra("expenseAmount",expense.expenseAmount)

                startActivity(intent)

            },
            onDelete = {expense ->
                db.expenseDao().delete(expense)
                loadData()

            }
        )

        binding.recyclerView.adapter = adapter

    }

}