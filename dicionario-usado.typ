#set document(title: "Dicionário dos dados que serão usados no software")
#set page(paper: "a4", margin: 2cm)
#set text(size: 10pt)

#let entidade(nome, celulas) = {
  heading(level: 2)[#nome]
  table(
    columns: (2fr, 1fr, 1fr, 2fr, 3fr),
    [*Atributo*], [*Tipo*], [*Tamanho*], [*RI*], [*Descrição*],
    ..celulas,
  )
}

= Dicionário de Dados

#entidade("Animal", (
  [id_animal], [Numérico], [], [chave primária], [Identificador do animal],
  [dataNascimento], [Data], [], [], [Data de nascimento],
  [nomeProprio], [Texto], [50], [Opcional], [Nome próprio do animal],
  [id_especie], [Numérico], [], [chave estrangeira de Espécie], [Espécie à qual o animal pertence],
  [dataEntradaRecinto], [Data], [], [], [Data de entrada no recinto],
  [id_recinto], [Numérico], [], [chave estrangeira de Recinto], [Recinto atual do animal],
))

#entidade("Recinto", (
  [id_recinto], [Numérico], [], [chave primária], [Identificador do recinto],
  [localizacao], [Texto], [50], [], [Localização do recinto dentro do zoológico],
  [capacidade], [Numérico], [], [], [Capacidade máxima do recinto],
))

#entidade("Terrestre", (
  [id_recinto], [Numérico], [], [chave primária e estrangeira de Recinto], [Identificador do recinto terrestre; chave herdada de Recinto],
  [area], [Numérico], [], [], [Área (m²) do recinto terrestre],
  [biomaEmulado], [Texto], [30], [], [Bioma emulado no recinto],
))

#entidade("Aquário", (
  [id_recinto], [Numérico], [], [chave primária e estrangeira de Recinto], [Identificador do aquário; chave herdada de Recinto],
  [tipoAgua], [Texto], [7], [Tipos possíveis: doce, salgada e salobra], [Tipo de água do aquário],
  [temperatura], [Numérico], [], [], [Temperatura mantida no aquário],
))

#entidade("ResponsabilidadeRecinto", (
  [id_pessoa], [Numérico], [], [chave primária e estrangeira de Pessoa], [Pessoa responsável pelo recinto],
  [id_recinto], [Numérico], [], [chave primária e estrangeira de Recinto], [Recinto sob responsabilidade],
))

#entidade("Funcionario (herdando atributos de Pessoa, que nao existem aqui)", (
  [id_funcionario], [Numérico], [], [chave primária], [Identificador do funcionario],
  [cpf], [Texto], [11], [], [CPF da pessoa],
  [nome], [Texto], [100], [], [Nome completo do funcionario],
  [funcao], [Texto], [50], [], [Função exercida pelo funcionário],
  [salario], [Numérico], [], [], [Salário do funcionário],
  [telefone], [Texto], [20], [], [Telefone de contato],
  ))

#entidade("Especie", (
  [id_especie], [Numérico], [], [chave primária], [Identificador da espécie],
  [nomeCientifico], [Texto], [50], [], [Nome científico da espécie],
  [expectativaVida], [Numérico], [], [], [Expectativa de vida da espécie],
  [habitatNatural], [Texto], [30], [], [Habitat natural da espécie],
  [nomePopular], [Texto], [30], [No original era uma tabela (podia haver vários nomes populares)],
     [Nome popular da espécie]
))

#entidade("Aquatica", (
  [id_especie], [Numérico], [], [chave primária e estrangeira de Especie], [Identificador da espécie aquática; chave herdada de Espécie],
  [tipoAgua], [Texto], [7], [Tipos possíveis: doce, salgada e salobra], [Tipo de água adequado à espécie],
  [temperaturaMinima], [Numérico], [], [], [Temperatura mínima adequada à espécie],
  [temperaturaMaxima], [Numérico], [], [], [Temperatura máxima adequada à espécie],
))

// #entidade("NomePopular", (
//   [id_especie], [Numérico], [], [chave estrangeira de Especie], [Espécie associada ao nome popular],
//   [id_nomePopular], [Numérico], [], [chave primária], [Identificador do nome popular],
//   [nomePopular], [Texto], [30], [], [Nome popular da espécie],
// ))

#entidade("EspeciesCompativeis", (
  [id_especie1], [Numérico], [], [chave primária e estrangeira de Especie], [Primeira espécie do par compatível],
  [id_especie2], [Numérico], [], [chave primária e estrangeira de Especie], [Segunda espécie do par compatível],
))

