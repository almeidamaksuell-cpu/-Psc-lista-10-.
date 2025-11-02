public class BancoDados {
    public static void main(String[] args) {
        
        System.out.println("=============== APRENDENDO SOBRE CARACTERES, ATRIBUTOS E METODOS ===============");
        System.out.println();
        
        Celular celular = new Celular("Iphone", "Modelo11", "Preto", "128GB");
        System.out.println("Objeto Criado: " + celular);
        celular.carregar();
        celular.fotografar();
        celular.pagamento();
        celular.reprodutor();
        
        System.out.println("-------------------------");
        
        Carro carro = new Carro("Preto", "Rilux", "Blindado", "Teto_solar");
        System.out.println("Objeto Criado: " + carro);
        carro.abastecer();
        carro.acelerar(); 
        carro.consumir();
        carro.frear();
        
        System.out.println("-------------------------");
        
        Caderno caderno = new Caderno("96_folhas", "Capa_dura", "Pautado", "Portugês");
        System.out.println("Objeto Criado: " + caderno);
        caderno.escrever();
        caderno.registrar();
        caderno.organizar();
        caderno.estudar();
        
        System.out.println("-------------------------");
        
        Dinheiro dinheiro = new Dinheiro("Papel", "Azul", "Nota100", "Benjamin_Fra");
        System.out.println("Objeto Criado: " + dinheiro);
        dinheiro.pagar();
        dinheiro.comprar();
        dinheiro.guardar();
        dinheiro.investir();
        
        System.out.println("-------------------------");
        
        Arvore arvore = new Arvore("Madeira", "Frutos", "Anos", "Raizes");
        System.out.println("Objeto Criado: " + arvore);
        arvore.oxigenar();
        arvore.frutificar();
        arvore.abrigar();
        arvore.ramificar();
        
        System.out.println("-------------------------");
        
        Calca calca = new Calca("Jeans", "Azul", "Tam_40", "Masculino");
        System.out.println("Objeto Criado: " + calca);
        calca.vestir();
        calca.aquecer();
        calca.esconder();
        calca.moldar();
        
        System.out.println("-------------------------");
        
        Espelho espelho = new Espelho("Forma", "Tamanho", "Grau_reflexao", "Material");
        System.out.println("Objeto Criado: " + espelho);
        espelho.refletir();
        espelho.ampliar();
        espelho.decorar();
        espelho.distorcer(); 
        
        System.out.println("-------------------------");
        
        Pessoa pessoa = new Pessoa("João Silva", 28, "123.456.789-00", "Parda");
        System.out.println("Objeto Criado: " + pessoa);
        pessoa.trabalhar();
        pessoa.estudar();
        pessoa.falar();
        pessoa.socializar();
        
        System.out.println("-------------------------");
        
        Aviao aviao = new Aviao("Branco", "Número", "Companhia_AE", "Tamanho");
        System.out.println("Objeto Criado: " + aviao);
        aviao.transportar();
        aviao.viajar();
        aviao.acelerar();
        aviao.aterrissar();
        
        System.out.println("-------------------------");
        
        Computador computador = new Computador("Sansung", "256GB", "5000Bateria", "Camera24MPX");
        System.out.println("Objeto Criado: " + computador);
        computador.registrar();
        computador.carregar();
        computador.teclar();
        computador.ligar();
        
        System.out.println("=================================================================================");
    }
}




       class Celular {
       private String marca;
       private String modelo;
       private String cor;
       private String armazenamento;

       public Celular(String marca, String modelo, String cor, String armazenamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.armazenamento = armazenamento;
        }

        public void carregar() {
        System.out.println("Celular " + modelo + " está carregando...");
        }

        public void fotografar() {
        System.out.println("Capturando uma imagem.");
        }

        public void pagamento() {
        System.out.println("Realizando pagamento por aproximação.");
        }

        public void reprodutor() {
        System.out.println("Reproduzindo música ou vídeo.");
        }
    
        public String toString() {
        return "Celular [Marca: " + marca + ", Modelo: " + modelo + ", Armazenamento: " + armazenamento + "]";
        }
        }

       class Carro {
       private String cor;
       private String modelo;
       private String protecao; 
       private String acessorio; 

       public Carro(String cor, String modelo, String protecao, String acessorio) {
        this.cor = cor;
        this.modelo = modelo;
        this.protecao = protecao;
        this.acessorio = acessorio;
        }

        public void abastecer() {
        System.out.println("Carro " + modelo + " está sendo abastecido.");
        }

        public void acelerar() {
        System.out.println("Acelerando o veículo.");
        }

        public void consumir() {
        System.out.println("Calculando consumo de combustível.");
        }

        public void frear() {
        System.out.println("Acionando os freios.");
        }

        public String toString() {
        return "Carro [Modelo: " + modelo + ", Cor: " + cor + ", Proteção: " + protecao + "]";
    }
}

        class Caderno {
        private String folhas;
        private String capa;
        private String pauta;
        private String materia;

        public Caderno(String folhas, String capa, String pauta, String materia) {
        this.folhas = folhas;
        this.capa = capa;
        this.pauta = pauta;
        this.materia = materia;
       }

        public void escrever() {
        System.out.println("Escrevendo anotações no caderno.");
       }

        public void registrar() {
        System.out.println("Registrando informações importantes.");
       }

        public void organizar() {
        System.out.println("Organizando as páginas por matéria.");
       }

        public void estudar() {
        System.out.println("Usando o caderno para estudar.");
       }

       public String toString() {
       return "Caderno [Capa: " + capa + ", Pauta: " + pauta + ", Matéria: " + materia + "]";
    }
}

      class Dinheiro {
      private String tipo;
      private String cor;
      private String valor; 
      private String figura;

      public Dinheiro(String tipo, String cor, String valor, String figura) {
        this.tipo = tipo;
        this.cor = cor;
        this.valor = valor;
        this.figura = figura;
       }

       public void pagar() {
        System.out.println("Usando " + valor + " para realizar um pagamento.");
       }

        public void comprar() {
        System.out.println("Comprando um produto.");
       }

        public void guardar() {
        System.out.println("Guardando o dinheiro na carteira.");
       }

        public void investir() {
        System.out.println("Alocando o dinheiro em um investimento.");
       }

       public String toString() {
       return "Dinheiro [Valor: " + valor + ", Tipo: " + tipo + ", Figura: " + figura + "]";
    }
}

      class Arvore {
      private String tronco;
      private String producao;
      private String idade;
      private String sustentacao;

      public Arvore(String tronco, String producao, String idade, String sustentacao) {
        this.tronco = tronco;
        this.producao = producao;
        this.idade = idade;
        this.sustentacao = sustentacao;
      }

      public void oxigenar() {
        System.out.println("A árvore realiza a fotossíntese e libera oxigênio.");
      }

      public void frutificar() {
        System.out.println("A árvore está produzindo " + producao + ".");
      }

      public void abrigar() {
        System.out.println("Fornecendo abrigo para animais.");
      }

      public void ramificar() {
        System.out.println("Os galhos se expandem.");
      }

      public String toString() {
      return "Arvore [Tronco: " + tronco + ", Produção: " + producao + ", Idade Estimada: " + idade + "]";
    }
}

      class Calca {
      private String tecido;
      private String cor;
      private String tamanho;
      private String genero;

      public Calca(String tecido, String cor, String tamanho, String genero) {
        this.tecido = tecido;
        this.cor = cor;
        this.tamanho = tamanho;
        this.genero = genero;
      }

      public void vestir() {
        System.out.println("Vestindo a calça de " + tecido + ".");
      }

      public void aquecer() {
        System.out.println("Fornecendo aquecimento.");
      }

      public void esconder() {
        System.out.println("Cobrindo o corpo.");
      }

      public void moldar() {
        System.out.println("Modelando a silhueta.");
      }

      public String toString() {
      return "Calca [Tecido: " + tecido + ", Cor: " + cor + ", Tamanho: " + tamanho + "]";
    }
}

      class Espelho {
      private String forma;
      private String tamanho;
      private String grauReflexao;
      private String material;

      public Espelho(String forma, String tamanho, String grauReflexao, String material) {
        this.forma = forma;
        this.tamanho = tamanho;
        this.grauReflexao = grauReflexao;
        this.material = material;
      }

      public void refletir() {
        System.out.println("O espelho está refletindo a luz.");
      }

      public void ampliar() {
        System.out.println("Ampliando a imagem (se for côncavo).");
      }

      public void decorar() {
        System.out.println("Servindo como objeto de decoração.");
      }

      public void distorcer() {
        System.out.println("Distorcendo a imagem refletida (se for irregular).");
      }

      public String toString() {
      return "Espelho [Forma: " + forma + ", Tamanho: " + tamanho + ", Material: " + material + "]";
    }
}

      class Pessoa {
      private String nome;
      private int idade; 
      private String cpf;
      private String cor;

      public Pessoa(String nome, int idade, String cpf, String cor) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.cor = cor;
      }

      public void trabalhar() {
        System.out.println(nome + " está trabalhando em suas tarefas.");
     }

      public void estudar() {
        System.out.println(nome + " está se dedicando aos estudos.");
     }

      public void falar() {
        System.out.println(nome + " está se comunicando.");
     }

      public void socializar() {
        System.out.println(nome + " está interagindo com outras pessoas.");
     }

      public String toString() {
      return "Pessoa [Nome: " + nome + ", Idade: " + idade + ", CPF: " + cpf + "]";
    }
}

      class Aviao {
      private String cor;
      private String numeroVoo;
      private String companhiaAerea;
      private String tamanho;

      public Aviao(String cor, String numeroVoo, String companhiaAerea, String tamanho) {
        this.cor = cor;
        this.numeroVoo = numeroVoo;
        this.companhiaAerea = companhiaAerea;
        this.tamanho = tamanho;
      }

      public void transportar() {
        System.out.println("Transportando passageiros e carga.");
      }

      public void viajar() {
        System.out.println("Realizando um voo para um novo destino.");
      }

      public void acelerar() {
        System.out.println("Aumentando a velocidade para decolagem ou em voo.");
      }

      public void aterrissar() {
        System.out.println("Pousando o avião na pista.");
      }

      public String toString() {
      return "Aviao [Companhia: " + companhiaAerea + ", Número: " + numeroVoo + ", Cor: " + cor + "]";
    }
}

      class Computador {
      private String marca;
      private String armazenamento;
      private String bateria;
      private String camera;

      public Computador(String marca, String armazenamento, String bateria, String camera) {
        this.marca = marca;
        this.armazenamento = armazenamento;
        this.bateria = bateria;
        this.camera = camera;
      }

      public void registrar() {
        System.out.println("Registrando dados no sistema.");
      }

      public void carregar() {
        System.out.println("Carregando o sistema operacional.");
      }

      public void teclar() {
        System.out.println("Entrada de dados via teclado.");
      }

      public void ligar() {
        System.out.println("Iniciando o computador.");
      }

      public String toString() {
      return "Computador [Marca: " + marca + ", Armazenamento: " + armazenamento + ", Bateria: " + bateria + "]";
    }
}