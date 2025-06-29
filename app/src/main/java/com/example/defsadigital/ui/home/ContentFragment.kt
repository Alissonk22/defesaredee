package com.example.defsadigital.ui.home

import android.os.Bundle
import android.text.Html
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.defsadigital.ContentRepository
import com.example.defsadigital.R
import com.example.defsadigital.databinding.FragmentContentBinding

class ContentFragment : Fragment() {

    private var _binding: FragmentContentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // MUDANÇA IMPORTANTE: Garantimos que os dados estão carregados AQUI.
        // O requireContext() fornece o contexto necessário que antes estava na MainActivity.
        // Nosso repositório é inteligente e só vai ler os arquivos na primeira vez.
        ContentRepository.carregarDados(requireContext())

        // Descobre qual o ID do destino atual (o item que foi clicado no menu)
        val destinationId = findNavController().currentDestination?.id

        // Converte o ID do item de menu para a "chave" de texto que usamos no JSON
        val contentKey = when (destinationId) {
            R.id.nav_inicio -> "inicio_corp"
            R.id.nav_pua -> "pua"
            R.id.nav_lgpd_corp -> "lgpd_corp"
            R.id.nav_dados_corp -> "dados_corp"
            R.id.nav_triade_seguranca -> "triade_seguranca"
            R.id.nav_lei_12737 -> "lei_12737"
            R.id.nav_iso_27000 -> "iso_27000"
            R.id.nav_ameacas_corp -> "ameacas_corp"
            R.id.nav_malware_corp -> "malware_corp"
            R.id.nav_email_corp -> "email_corp"
            R.id.nav_senhas_corp -> "senhas_corp"
            R.id.nav_redes_corp -> "redes_corp"
            R.id.nav_byod_corp -> "byod_corp"
            R.id.nav_seguranca_fisica -> "seguranca_fisica"
            R.id.nav_backup_corp -> "backup_corp"
            R.id.nav_incidentes -> "incidentes"
            R.id.nav_quiz -> "inicio_corp" // Se clicar no quiz por engano, mostra o início
            else -> "inicio_corp" // Padrão para a tela de início
        }

        // Busca o conteúdo correspondente no nosso repositório
        val conteudo = ContentRepository.getConteudoPorChave(contentKey)

        // Atualiza a tela com as informações encontradas
        conteudo?.let {
            binding.textTitle.text = it.titulo

            // Converte o texto com tags HTML para um texto formatado
            val textoFormatado = Html.fromHtml(it.texto, Html.FROM_HTML_MODE_LEGACY)
            binding.textBody.text = textoFormatado

            // Lógica para carregar a imagem
            val imageName = it.chave_imagem
            val imageId = resources.getIdentifier(imageName, "drawable", requireContext().packageName)

            Glide.with(this)
                .load(imageId)
                .placeholder(R.drawable.side_nav_bar)
                .error(R.drawable.side_nav_bar)
                .into(binding.imageHeader)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}