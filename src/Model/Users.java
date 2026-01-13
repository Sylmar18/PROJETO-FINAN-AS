package Model;

public class Users {


        private int id;
        private String name;
        private String username;
        private String cpf;


        public Users(int id, String name, String username, String cpf){

            this.id = id;
            this.name = name;
            this.username = username;
            this.cpf = cpf;
        }

        public int getId(){
            return id;
        }
        public String getName(){
            return name;
        }
        public String getUsername(){
            return username;
        }
        public String getCpf(){
            return cpf;
        }
        private boolean validCpf(String cpf){
            if(!cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")){
                 return false;
            }
            cpf = cpf.replace(".","").replace("-", "");

            return cpf.length() == 11;
        }
        

}
