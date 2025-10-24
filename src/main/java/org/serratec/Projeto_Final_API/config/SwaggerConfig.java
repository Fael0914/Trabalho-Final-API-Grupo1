package org.serratec.Projeto_Final_API.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * 🎨 Configuração do Swagger (Springdoc OpenAPI 3)
 *
 * Documentação interativa da API do projeto final de E-Commerce,
 * desenvolvida pelo Grupo 1 - Serratec.
 *
 * Acesse:
 * ➤ http://localhost:8080/swagger-ui/index.html
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("🌍 Servidor Local - Ambiente de Desenvolvimento")
                ))
                .info(new Info()
                        .title("🛒 Projeto Final - API E-Commerce")
                        .version("1.0.0")
                        .description("""
                                💡 **Descrição do Projeto**
                                
                                Este projeto foi desenvolvido como parte do módulo final do curso de Java com Spring Boot
                                do *Serratec*. O objetivo é simular um sistema completo de E-Commerce com cadastro, 
                                controle e gerenciamento de produtos, categorias, clientes e pedidos.
                                
                                ---
                                🧩 **Principais Funcionalidades**
                                • CRUD de Categorias e Produtos (com vínculo entre eles)  
                                • Cadastro de Clientes com integração ao serviço externo ViaCEP  
                                • Envio de e-mail automático ao cadastrar/editar cliente  
                                • Registro e controle de Pedidos (com status, valores e desconto)  
                                • Relacionamento N:N entre Produtos e Pedidos  
                                • Tratamento global de exceções com @ControllerAdvice  
                                • Documentação interativa com Swagger (OpenAPI)
                                
                                ---
                                🚀 **Parte Individual**
                                Cada integrante adiciona uma funcionalidade própria, explorando recursos aprendidos durante o curso.
                                
                                ---
                                👥 **Equipe - Grupo 1**
                                • Gabriel Marochi  
                                • Isabella Machado  
                                • Jessé Siqueira  
                                • Rafael Amaral  
                                • Miguel Stael  
                                • Thais Nubia Turl
                                
                                ---
                                📦 **Repositório GitHub**
                                🔗 https://github.com/Fael0914/Trabalho-Final-API-Grupo1.git
                                """)
                        .contact(new Contact()
                                .name("Grupo 1 - Projeto Final ECommerce")
                                .email("contato@serratec.org")
                                .url("https://github.com/Fael0914/Trabalho-Final-API-Grupo1.git"))
                        .license(new License()
                                .name("Apache 2.0 License")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html"))
                );
    }
}
