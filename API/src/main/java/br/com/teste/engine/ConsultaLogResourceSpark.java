package br.com.teste.engine;

import static spark.Spark.before;
import static spark.Spark.delete;
import static spark.Spark.get;
import static spark.Spark.options;
import static spark.Spark.post;

import br.com.teste.service.ControleFuncionarioService;
import br.com.teste.utils.JsonTransformer;

public class ConsultaLogResourceSpark {

    private static final ControleFuncionarioService funcionarioService = new ControleFuncionarioService();

    public static void main(String[] args) {
        habilitarCors("*", "*", "*");

        JsonTransformer json = new JsonTransformer();

        post("api-bank/persistir-funcionario",
                (request, response) -> funcionarioService.persistirFuncionario(request.body()), json);

        get("api-bank/recuperar-funcionario/:id",
                (request, response) -> funcionarioService.recuperarFuncionario(Long.valueOf(request.params("id"))), json);

        get("api-bank/recuperar-funcionarios",
                (request, response) -> funcionarioService.recuperarFuncionarios(), json);

        delete("api-bank/remover-funcionario",
                (request, response) -> funcionarioService.excluirFuncionario(request.body()), json);
    }

    private static void habilitarCors(String origin, String methods, String headers) {
        options("/*", (request, response) -> {
            String requestHeaders = request.headers("Access-Control-Request-Headers");
            if (requestHeaders != null) {
                response.header("Access-Control-Allow-Headers", requestHeaders);
            }

            String requestMethod = request.headers("Access-Control-Request-Method");
            if (requestMethod != null) {
                response.header("Access-Control-Allow-Methods", requestMethod);
            }
            return "OK";
        });

        before((request, response) -> {
            response.header("Access-Control-Allow-Origin", origin);
            response.header("Access-Control-Allow-Methods", methods);
            response.header("Access-Control-Allow-Headers", headers);
            response.type("application/json");
        });
    }
}
