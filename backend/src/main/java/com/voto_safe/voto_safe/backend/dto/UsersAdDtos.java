package com.voto_safe.voto_safe.backend.dto;
import java.time.LocalDate;


public class UsersAdDtos {
    
    // interface para que reciba la data de una SQL personalizada creada por mi. (el programador mas gozu de su cerro)
    public interface dataUsers{
        Long getTotalUsers();
        Long getTotalUsersVotaron(); 
        Long getTotalUsersNoVotaron();
        Long getTotalUsersAdmin();
        Long getTotalUsersNormales();
    }


    // esto es basicamente la 'respuesta' de usuarios que recibiremos desde la BD
    public interface dataUsersFilters {
        String getNombres();
        String getDni();
        String getApellidos();
        LocalDate getFechaNacimiento();
        String getTipoUsuario();
        String getDepartamento();
        Boolean getActivo();
        Boolean getParticipo();
    }


    @NoArgsConstructor
    @AllArgsConstructor
    public static class dataUsersFiltersDtos {
        private String searchTerm;
        private String departamento;
        private String tipoUser;
        private Boolean estadoVoto;
        private Integer page;
        private Integer limit;

        


        public dataUsersFiltersDtos(String searchTerm, String departamento, String tipoUser, Boolean estadoVoto, Integer page, Integer limit) {
            this.searchTerm = searchTerm;
            this.departamento = departamento;
            this.tipoUser = tipoUser;
            this.estadoVoto = estadoVoto;
            this.page = page;
            this.limit = limit;

        }      

        public String getSearchTerm() {return searchTerm; }
        public String getDepartamento() {return departamento; }
        public String getTipoUser() {return tipoUser; }
        public Boolean getEstadoVoto() {return estadoVoto; }
        public Integer getPage() {return page; }
        public Integer getLimit() {return limit; }

        public void setSearchTerm(String searchTerm) {this.searchTerm = searchTerm; }
        public void setDepartamento(String departamento) {this.departamento = departamento; }
        public void setTipoUser(String tipoUser) {this.tipoUser = tipoUser; }
        public void setEstadoVoto(Boolean estadoVoto) {this.estadoVoto = estadoVoto; }
        public void setPage(Integer page) {this.page = page; }
        public void setLimit(Integer limit) {this.limit = limit; }
        

    }

}
