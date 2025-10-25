# desafio-santander


## Instalação com Docker compose

Como setup você precisa apenas do docker + docker-compose instalado e configurado, e um usuario com permissões suficientes para executa-lo (sudo ou admin pode ser necessário). Os arquivos compilados e binários estão disponíveis no repositório para agilizar este processo, então não será necessário compilar o codigo, porém, caso precise veja a seção Instalação Manual. Para rodar utilizando o docker apenas utilize o comando:

```
docker-compose up
```

## Tokens e Autenticação

Estou utilizando a versão gratuita do Auth0, como este projeto é apenas uma demo, deixarei aqui as credenciais para geração do token

```
curl --request POST \
  --url https://dev-s1o1lhpheekdoqiz.us.auth0.com/oauth/token \
  --header 'content-type: application/json' \
  --data '{
    "client_id":"epCoRaS8LEvaS5sQWImHHo1rGlDR49yD",
    "client_secret":"30FCdyPTjxrppvj_Fci2SzrwNRXPkbR0yF_TLE93X554NiGhuvAJ0vamSPzfofzM",
    "audience":"https://dev-s1o1lhpheekdoqiz.us.auth0.com/api/v2/",
    "grant_type":"client_credentials"
  }'
```

## Exemplos

Abaixo alguns exemplos de chamadas dos endpoints com o formato de request/response. Assim que o programa subir você ja pode fazer chamadas, eu deixei algumas agencias teste pre-cadastradas utilizando DB migration.

```
#GET
curl --location 'http://localhost:8080/desafio/distancia?posX=10.2&posY=-10.5' --header 'Authorization: Bearer token'
#RESPONSE 200
{
    "distancias": [
        {
            "nome": "AGENCIA_4",
            "distancia": 3.505709629
        },
        {
            "nome": "AGENCIA_2",
            "distancia": 14.50137924
        },
        {
            "nome": "AGENCIA_1",
            "distancia": 17.4668257
        },
        {
            "nome": "AGENCIA_3",
            "distancia": 19.67968496
        }
    ]
}

#POST
curl --location 'http://localhost:8080/desafio/cadastrar' 
--header 'Content-Type: application/json' --header 'Authorization: Bearer token'
--data '{
  "nome": "NOVA_AGENCIA2",
  "posX": 413.4,
  "posY": -343.21
}'
#RESPONSE 201
{
    "id": 8,
    "nome": "NOVA_AGENCIA2",
    "posX": 413.4,
    "posY": -343.21
}
```

## Documentação

Documentação extra está disponivel na pasta `app/target/site/index.html` e `app/target/site/apidocs/index.html` lá você terá acesso a um site com toda a documentação das classes, dependencias, maven, testes, metricas de qualidade de codigo etc.

## Instalação Manual

*Caso esteja utilizando a Instalação via Docker compose, pule esta seção.*

Para instalar o app você precisa ter um setup Java 11 (openjdk preferencialmente) + Maven. A primeira instalação pode ser bastante demorada, já que precisamos baixar todas as dependencias do Maven, porém as instalações seguintes serão consideravelmente mais rápidas. Para instalar use o comando abaixo no diretorio raiz (desafio-santander):
```
mvn -f app clean install
```
Este app utiliza banco de dados, nesse caso você pode usar um postgres local, ou qualquer outro banco de sua preferencia (e configurar a conexão em app/src/main/resources/application/yml). Eu sugiro utilizar o Postgres via Docker, para isso use o comando abaixo:
```
docker run --name desafio-postgres -e POSTGRES_USER=brendan -e POSTGRES_PASSWORD=123456 -e POSTGRES_DB=desafio -e POSTGRES_HOST_AUTH_METHOD=trust -p 5432:5432 -d desafio
```
E finalmente, para rodar o programa, basta: 
```
java -jar app/target/desafio.jar
```

## Notas sobre o programa

Eu já tinha desenvolvido um microsserviço springboot bastante similar a esta proposta no repositorio https://github.com/brbuckley/productms. Ele foi utilizado na minha defesa de TCC, e o sistema inteiro inclusive documentação era em inglês. Consegui reaproveitar boa parte do código, e tenho costume de programar em inglês, por isso boa parte do codigo deste desafio, exceto por alguns nomes de variaveis estão em inglês.

Sobre os testes, infelizmente não foi possível construir uma suíte de testes completa para este microsserviço, o esqueleto inicial comporta testes unitarios, integração, e ponta a ponta, e o próprio pom.xml já está configurado para rodá-los. Porém, não foi possível garantir a cobertura dos testes no tempo de entrega, acabei priorizando outros detalhes do código.

Sobre o excesso de código e configuração: Entendi que a proposta era se assemelhar ao máximo a um projeto real para um cliente, e isso envolve muitos detalhes, modularidade, organização de pastas, qualidade de código, linting, etc. Nesse caso, eu tentei replicar o padrão de qualidade de código que utilizo ha anos no mercado, oque fez um código inicialmente enxuto se tornar bem mais encorpado
