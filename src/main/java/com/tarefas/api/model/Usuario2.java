package com.tarefas.api.model;

import org.hsqldb.lib.RCData;

import lombok.Data;
import lombok.NoArgsConstructor;





RCData
@NoArgsConstructor
@AllArgsConstructor
@Entity(name ="tb_usuario")

public class Usuario2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY ) //AUTOGERAÇÃO DE ID NESSE CASO

    @Column(name =  "ID_USUARIO") //Column serve para customizar, isso vai de acordo com sua preferencia
    private Long id;

    @Column(name = "NOME_USUARIO",nullable = false) //nullable para tornar o campo obrigatorio no banco
    private String nome;

    @Column(name = "CPF_USUARIO",nullable = false, unique = true) // unique o campo passa a ser unoco, não posso tem 2 campos com mesmo valor
    private String cpf;

    @Column(name = "EMAIL_USUARIO",nullable = false, unique = true)
    private String email;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "DT_NASC_USUARIO",nullable = false)
    private LocalDate dataNascimento;//1995-07-28

    @Column(name = "SENHA_USUARIO",nullable = false)
    private String senha;

    @Column(name = "USUARIO_ATIVO",nullable = false)
    private boolean ativo;

}