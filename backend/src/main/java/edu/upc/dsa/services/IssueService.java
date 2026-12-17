package edu.upc.dsa.services;

import edu.upc.dsa.domain.to.IssueTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.apache.log4j.Logger;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

/** Denuncias de abusos (rutas dummy: no se guarda nada en la base de datos). */
@Api(value = "/issue", description = "Denuncias de abusos")
@Path("/issue")
public class IssueService {

    private static final Logger logger = Logger.getLogger(IssueService.class);

    @POST
    @ApiOperation(value = "Enviar una denuncia", notes = "Solo muestra la denuncia recibida por la consola")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Denuncia recibida"),
            @ApiResponse(code = 400, message = "Faltan datos")
    })
    @Path("/")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addIssue(IssueTO issue) {
        if (issue == null || issue.getMessage() == null || issue.getMessage().isEmpty())
            return Response.status(400).build();
        logger.info("Denuncia recibida: " + issue);
        return Response.status(201).build();
    }

    @GET
    @ApiOperation(value = "Listado de denuncias", notes = "Devuelve denuncias de ejemplo (dummy)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Listado", response = IssueTO.class, responseContainer = "List")
    })
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getIssues() {
        List<IssueTO> issues = new ArrayList<>();
        issues.add(new IssueTO("15/12/2026", "Insultos en el ranking", "Un jugador tiene un nombre ofensivo", "marc"));
        issues.add(new IssueTO("16/12/2026", "Trampas", "Alguien tiene una puntuación imposible en el nivel 1", "eric"));
        issues.add(new IssueTO("17/12/2026", "Spam", "Un usuario se registra muchas veces con correos falsos", "dani"));
        logger.info("Listado de denuncias pedido");
        GenericEntity<List<IssueTO>> entity = new GenericEntity<List<IssueTO>>(issues) {};
        return Response.status(200).entity(entity).build();
    }
}
