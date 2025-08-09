package com.yss.todolist

import android.content.DialogInterface
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var item : EditText
    lateinit var add : Button
    lateinit var listView: ListView

    var itemList = ArrayList<String>()

    var fileHelper = fileHelper()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

            item = findViewById(R.id.editText)
            add = findViewById(R.id.button)
            listView = findViewById(R.id.list)

            itemList = fileHelper.readData(this)

            var arrayAdapter = ArrayAdapter(this,android.R.layout.simple_list_item_1,android.R.id.text1,itemList)

            listView.adapter = arrayAdapter

            add.setOnClickListener {

                var itemName : String = item.text.toString()
              /* if(itemName.isNotEmpty()) {
                   itemList.add(0, itemName)
               }

               */
                itemList.add(0,itemName)
                item.setText("")
                fileHelper.writeData(itemList,applicationContext)
                arrayAdapter.notifyDataSetChanged()
            }

            listView.setOnItemClickListener { adapterView, view, position, l ->

                var alert = AlertDialog.Builder(this)
                alert.setTitle("Delete")
                alert.setMessage("Do you want to delete this from this list?")
                alert.setCancelable(false)
                alert.setNegativeButton("No", DialogInterface.OnClickListener { dialogInterface, i ->

                    dialogInterface.cancel()

                })
                alert.setPositiveButton("Yes", DialogInterface.OnClickListener { dialogInterface, i ->

                    itemList.removeAt(position)
                    arrayAdapter.notifyDataSetChanged()
                    fileHelper.writeData(itemList,applicationContext)

                })

                alert.create().show()

        }

        }
    }
