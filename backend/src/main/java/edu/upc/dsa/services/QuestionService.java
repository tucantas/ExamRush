package edu.upc.dsa.services;

import edu.upc.dsa.domain.requests.QuestionRequest;
import edu.upc.dsa.domain.to.ErrorTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.apache.log4j.Logger;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Api(value = "/question", description = "Consultas sobre la aplicación")
@Path("/question")
public class QuestionService {

    final static Logger logger = Logger.getLogger(QuestionService.class);

    @POST
    @ApiOperation(
            value = "Enviar una consulta",
            notes = "No se guarda en la base de datos, solo se muestra por consola"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    code = 201,
                    message = "Consulta recibida",
                    response = QuestionRequest.class
            ),
            @ApiResponse(
                    code = 400,
                    message = "Falta el título o el mensaje",
                    response = ErrorTO.class
            )
    })
    @Path("/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addQuestion(QuestionRequest q) {

        if (q == null || q.getTitle() == null || q.getTitle().isEmpty() || q.getMessage() == null || q.getMessage().isEmpty()) {

            logger.warn("consulta sin título o sin mensaje");
            return Respuestas.error(400, "Faltan el título o el mensaje de la consulta."
            );
        }

        logger.info("consulta recibida: " + q);

        return Response.status(201)
                .entity(q)
                .build();
    }
}
