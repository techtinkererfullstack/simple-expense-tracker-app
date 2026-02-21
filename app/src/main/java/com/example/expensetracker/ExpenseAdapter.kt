package com.example.expensetracker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.databinding.ExpenseListBinding

class ExpenseAdapter(
    private val list: List<Expense>,
    private val onEdit:(Expense)-> Unit,
    private val onDelete:(Expense)-> Unit,
): RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder>() {

    inner class ExpenseViewHolder(val binding: ExpenseListBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ExpenseViewHolder {
        val binding = ExpenseListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ExpenseViewHolder,
        position: Int
    ) {
        val expense = list[position]


        holder.binding.dateTV.text = expense.date.toString()
        holder.binding.expenseAmountTV.text = expense.expenseAmount.toString()
        holder.binding.expenseDetailsTV.text = expense.expenseDetails.toString()
        holder.binding.expenseCategory.text = expense.expenseCategory.toString()



        holder.binding.editBTN.setOnClickListener {
            onEdit(expense)
        }
        holder.binding.deleteBTN.setOnClickListener {
            onDelete(expense)
        }
    }

    override fun getItemCount(): Int = list.size


}