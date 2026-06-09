package br.edu.posutfpr.usandosqlite

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.edu.posutfpr.usandosqlite.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setButtonLinstener()
    }

    private fun setButtonLinstener() {
        binding.btIncluir.setOnClickListener {
            btIncluirOnClick()
        }

        binding.btAlterar.setOnClickListener {
            btAlterarOnClick()
        }

        binding.btExcluir.setOnClickListener {
            btExcluirOnClick()
        }

        binding.btPesquisar.setOnClickListener {
            btPesquisarOnClick()
        }

        binding.btListar.setOnClickListener {
            btListarOnClick()
        }
    }

    private fun btIncluirOnClick() {

    }

    private fun btAlterarOnClick() {

    }

    private fun btExcluirOnClick() {

    }

    private fun btPesquisarOnClick() {

    }

    private fun btListarOnClick() {

    }

}