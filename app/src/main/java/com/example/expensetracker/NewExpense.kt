package com.example.expensetracker

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.expensetracker.databinding.ActivityNewExpenseBinding

class NewExpense : AppCompatActivity() {
    private lateinit var binding: ActivityNewExpenseBinding

    private lateinit var db: AppDatabase

    private var orderid = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNewExpenseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //getDatabase function called
        db = AppDatabase.getDatabase(this)

        orderid =intent.getIntExtra("id",-1)

        if (orderid!=-1){

            binding.dateET.setText(intent.getStringExtra("date"))
            binding.expenseCategoryET.setText(intent.getStringExtra("category"))
            binding.expenseDetailsET.setText(intent.getStringExtra("details"))
            binding.expenseAmountET.setText(intent.getStringExtra("amount"))


        }

        binding.saveButton.setOnClickListener {
            val date = binding.dateET.text.toString()
            val category = binding.expenseCategoryET.text.toString()
            val details = binding.expenseDetailsET.text.toString()
            val amount = binding.expenseAmountET.text.toString()


            if (orderid== -1){
                //insert
                val expense = Expense(expenseCategory = category, expenseDetails = details, expenseAmount = amount, date = date)
                db.expenseDao().insert(expense)

            }else{
                //Update
                val expense =Expense(id=orderid,expenseCategory = category, expenseDetails = details, expenseAmount = amount, date = date)
                db.expenseDao().update(expense)
            }
            Toast.makeText(this@NewExpense, "Expense saved successfully", Toast.LENGTH_SHORT).show()
            finish()


        }


    }
}