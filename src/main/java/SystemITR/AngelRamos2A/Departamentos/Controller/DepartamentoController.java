package SystemITR.AngelRamos2A.Departamentos.Controller;

import SystemITR.AngelRamos2A.Departamentos.DTO.DepartamentoDTO;
import SystemITR.AngelRamos2A.Departamentos.Entity.DepartamentosEntity;
import SystemITR.AngelRamos2A.Departamentos.Service.DepartamentosService;
import SystemITR.AngelRamos2A.Response.ApiResponse;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/departamentos")
@CrossOrigin
public class DepartamentoController {
    /**
     * Inyectando la capa service sobre el controller
     */
    private final DepartamentosService service;

    public DepartamentoController(DepartamentosService service) {
        this.service = service;
    }

    /**
     * Nuevo recursos : Ingresar información -> POST
     * Obtener recursos: GET
     * Actualizar recursos: PUT / PATCH
     * Eliminar recursos: DELETE
     */
    @PostMapping
    public ResponseEntity<ApiResponse<DepartamentoDTO>> nuevoDepartamento(@Valid @RequestBody DepartamentoDTO json){
        try{
            DepartamentoDTO dto = service.nuevoDepartamento(json);
            if (dto != null){
                ApiResponse<DepartamentoDTO> respuesta = new ApiResponse<>(true, "Datos ingresados exitosamente", dto);
                return ResponseEntity.ok(respuesta);
            }
            log.warn("Intento de insersión fallido: " + json);
            ApiResponse<DepartamentoDTO> respuestaFallida = new ApiResponse<>(false, "Intento fallido de insersion",null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestaFallida);

        }catch (Exception e){
            log.error("El proceso presentó un fallo inesperado, consulte con el administrador.");
            e.printStackTrace();
            ApiResponse<DepartamentoDTO> respuesta = new ApiResponse<>(false, "El proceso no se pudo completar", json);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
        }

    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartamentoDTO>>> obtenerDatos(){ //Se agrega una lista porque retorna varios objetos
        try{
            List<DepartamentoDTO> lista = service.obtenerTodo();
            if (lista != null){
                log.info("Datos de departamentos consultados exitosamente");
                ApiResponse<List<DepartamentoDTO>> respuestaExito = new ApiResponse<>(true, "Datos encontrados", lista);
                return ResponseEntity.ok(respuestaExito);
            }
            log.info("Datos no encontrados");
            ApiResponse<List<DepartamentoDTO>> respuestaNoEncontrada = new ApiResponse<>(true, "Datos encontrados", null);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(respuestaNoEncontrada);
        }
        catch (Exception e){
            log.error("El proceso presentó un fallo inesperado, consulte con el administrador.");
            e.printStackTrace();
            ApiResponse<List<DepartamentoDTO>> respuesta = new ApiResponse<>(false, "El proceso no se pudo completar", null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
        }
    }

    //PathVariable lo que hace es capturar un valor por URL, lo que hace es trasladar lo que viene y guardarlo en su variable que es id
    //Lo guarda en su variable
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartamentoDTO>> obtenerDatosPorId(@PathVariable Long id){
        try{
            DepartamentoDTO dto = service.buscarDepartamento(id);
            if(dto != null){
                log.info("Se obtuvieron los datos del departamento: " + dto);
                ApiResponse<DepartamentoDTO> respuestaExito = new ApiResponse<>(true,"Se obtuvieron los datos del departamento con id: " + id, dto);
                return ResponseEntity.ok(respuestaExito);
            }
            log.info("Datos no encontrados con ID: " + id);
            ApiResponse<DepartamentoDTO> respuestaNoEncontrada = new ApiResponse<>(false, "Datos no encontrados con ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuestaNoEncontrada);
        }
        catch (Exception e){
            log.error("Error critico, al obtener el departamento por ID: " + id);
            e.printStackTrace(); //sirve para que de mayores detalles de donde ha sucedido el error
            ApiResponse<DepartamentoDTO> respuestaError = new ApiResponse<>(false, "Error critico, al obtener el departamento por ID: " + id);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body((respuestaError));
        }
        //log sirve para dejar evidencia de las acciones que se han ido ejecutando en el servidor, ese historial solo queda registrado en el servidor
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarDepartamento(@PathVariable Long id){
        try{
            boolean respuesta = service.eliminarData(id);
            if (respuesta){
                log.info("Departamento con ID: " + " eliminado");
                ApiResponse<Void> respuestaExitosa = new ApiResponse<>(true, "Departamento con ID: " + id + " eliminado");
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body(respuestaExitosa);
            }
            log.info("Departamento con ID:" + id + ", no fue encontrado");
            ApiResponse<Void> respuestaNoEncontrada = new ApiResponse<>(false, "Departamento con ID: " + id + ", No fue encontrado");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuestaNoEncontrada);
        }
        catch (Exception e){
            log.error("Error critico, al eliminar el departamento por ID: " + id);
            e.printStackTrace(); //sirve para que de mayores detalles de donde ha sucedido el error
            ApiResponse<Void> respuestaError = new ApiResponse<>(false, "Error critico, al eliminar el departamento por ID: " + id);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body((respuestaError));
        }
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<DepartamentoDTO>> actualizarData(@PathVariable Long id, @Valid @RequestBody DepartamentoDTO dto){
        try{
            DepartamentoDTO data = service.actualizar(id, dto);
            if (data != null){
                log.info("Departamento con ID: " + id + " ha sido actualizado");
                ApiResponse<DepartamentoDTO> respuestaExitosa = new ApiResponse<>(true, "Departamento con ID: " + id + " ha sido actualizado");
                return  ResponseEntity.ok(respuestaExitosa);
            }
            log.warn("El departamento con ID: " + id + " tuvo un intento de actualización");
            ApiResponse<DepartamentoDTO> respuestaNoCompletada = new ApiResponse<>(false, "No se pudo completar la actulaizacion del departamento con ID: " + id);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestaNoCompletada);
        }
        catch (Exception e){
            log.error("Error critico, al actualizar el departamento por ID: " + id);
            e.printStackTrace(); //sirve para que de mayores detalles de donde ha sucedido el error
            ApiResponse<DepartamentoDTO> respuestaError = new ApiResponse<>(false, "Error critico, al actualizar el departamento por ID: " + id);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body((respuestaError));
        }
    }

    //Busqueda por abreviatura
    @GetMapping("/abreviatura/{abreviatura}") //
    public ResponseEntity<ApiResponse<DepartamentoDTO>> buscarPorAbreviatura(@PathVariable String abreviatura){
        try{
            DepartamentoDTO data = service.buscarAbreviatura(abreviatura);
            if(data != null){
                log.info("Departamento encontrado con abreviatura: " + abreviatura);
                ApiResponse<DepartamentoDTO> respuestaExito = new ApiResponse<>(true,"Se obtuvieron los datos del departamento con abreviatura: " + abreviatura, data);
                return ResponseEntity.ok(respuestaExito);
            }
            log.warn("Departamento no encontrado: " + abreviatura);
            ApiResponse<DepartamentoDTO> respuestaNoEncontrada = new ApiResponse<>(false, "Departamento no encontrado: " + abreviatura);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuestaNoEncontrada);
        }
        catch (Exception e){
            log.error("Error critico, al obtener el departamento por abreviatura: " + abreviatura);
            e.printStackTrace(); //sirve para que de mayores detalles de donde ha sucedido el error
            ApiResponse<DepartamentoDTO> respuestaError = new ApiResponse<>(false, "Error critico, al obtener el departamento por abreviatura: " + abreviatura);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body((respuestaError));
        }
    }
}
