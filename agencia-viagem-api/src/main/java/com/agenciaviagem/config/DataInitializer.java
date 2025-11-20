package com.agenciaviagem.config;

import com.agenciaviagem.model.Destino;
import com.agenciaviagem.model.PerfilUsuario;
import com.agenciaviagem.model.Usuario;
import com.agenciaviagem.repository.DestinoRepository;
import com.agenciaviagem.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Componente para inicializar dados no banco de dados
 * Executa automaticamente na inicialização da aplicação
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private DestinoRepository destinoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Inicializar usuários apenas se não existirem
        if (usuarioRepository.count() == 0) {
            System.out.println("Inicializando usuários padrão...");
            
            // Admin
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("senha123"));
            admin.setEmail("admin@agenciaviagem.com");
            admin.setPerfil(PerfilUsuario.ROLE_ADMIN);
            admin.setAtivo(true);
            usuarioRepository.save(admin);

            // User
            Usuario user = new Usuario();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("senha123"));
            user.setEmail("user@agenciaviagem.com");
            user.setPerfil(PerfilUsuario.ROLE_USER);
            user.setAtivo(true);
            usuarioRepository.save(user);

            // Felipe
            Usuario felipe = new Usuario();
            felipe.setUsername("felipe");
            felipe.setPassword(passwordEncoder.encode("senha123"));
            felipe.setEmail("felipe@agenciaviagem.com");
            felipe.setPerfil(PerfilUsuario.ROLE_USER);
            felipe.setAtivo(true);
            usuarioRepository.save(felipe);

            System.out.println("✅ Usuários criados com sucesso!");
        }

        // Inicializar destinos apenas se não existirem
        if (destinoRepository.count() == 0) {
            System.out.println("Inicializando destinos de exemplo...");

            destinoRepository.save(createDestino(
                "Rio de Janeiro",
                "Rio de Janeiro, Brasil",
                "A Cidade Maravilhosa oferece praias icônicas, o famoso Cristo Redentor e uma vida noturna vibrante.",
                2500.00,
                "Cristo Redentor, Pão de Açúcar, Copacabana, Ipanema, Lapa",
                4.8,
                156
            ));

            destinoRepository.save(createDestino(
                "São Paulo",
                "São Paulo, Brasil",
                "A capital financeira do Brasil combina cultura, gastronomia e arquitetura moderna.",
                1800.00,
                "Avenida Paulista, MASP, Parque Ibirapuera, Mercado Municipal, Beco do Batman",
                4.5,
                203
            ));

            destinoRepository.save(createDestino(
                "Salvador",
                "Bahia, Brasil",
                "Berço da cultura afro-brasileira, com praias paradisíacas e o famoso Pelourinho.",
                2200.00,
                "Pelourinho, Elevador Lacerda, Praia do Porto da Barra, Mercado Modelo, Farol da Barra",
                4.7,
                89
            ));

            destinoRepository.save(createDestino(
                "Gramado",
                "Rio Grande do Sul, Brasil",
                "Cidade serrana com clima europeu, famosa pelo Natal Luz e arquitetura charmosa.",
                1900.00,
                "Lago Negro, Mini Mundo, Snowland, Rua Coberta, Fábrica de Chocolate",
                4.9,
                312
            ));

            destinoRepository.save(createDestino(
                "Foz do Iguaçu",
                "Paraná, Brasil",
                "Lar das majestosas Cataratas do Iguaçu, uma das 7 Maravilhas Naturais do Mundo.",
                2800.00,
                "Cataratas do Iguaçu, Parque das Aves, Itaipu Binacional, Marco das Três Fronteiras",
                5.0,
                427
            ));

            destinoRepository.save(createDestino(
                "Fernando de Noronha",
                "Pernambuco, Brasil",
                "Arquipélago paradisíaco com praias de águas cristalinas e rica vida marinha.",
                5500.00,
                "Baía do Sancho, Baía dos Porcos, Mirante dos Golfinhos, Projeto Tamar",
                5.0,
                178
            ));

            System.out.println("✅ Destinos criados com sucesso!");
        }

        System.out.println("========================================");
        System.out.println("✅ Inicialização de dados concluída!");
        System.out.println("========================================");
    }

    private Destino createDestino(String nome, String localizacao, String descricao, 
                                   double preco, String atracoes, double avaliacao, int totalAvaliacoes) {
        Destino destino = new Destino();
        destino.setNome(nome);
        destino.setLocalizacao(localizacao);
        destino.setDescricao(descricao);
        destino.setPreco(BigDecimal.valueOf(preco));
        destino.setAtracoesTuristicas(atracoes);
        destino.setAvaliacaoMedia(BigDecimal.valueOf(avaliacao));
        destino.setTotalAvaliacoes(totalAvaliacoes);
        return destino;
    }
}
