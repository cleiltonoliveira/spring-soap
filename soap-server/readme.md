
Esta API configura um simples web service SOAP

No arquivo resources/countries.xsd está especificado os campos enviados ou retornados na request.  
As classes do pacote /gen são gerados automaticamente ao rodar um mvm compile. Os arquivos são gerados em tempo de build baseado na especificação do arquivo xsd.

A classe CountryEndpoint implementa o endpoint soap.

CountryRepository retorna os dados em mock.

A classe WebServiceConfig realiza a configuração do serviço soap

Testing:  
curl --header "content-type: text/xml" -d @request.xml http://localhost:8080/ws
