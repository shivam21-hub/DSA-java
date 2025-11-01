package OOPS;

public class Students {
        // CREATING A NEW DATA TYPE WITH MULTIPLE ATTRIBUTES
        String Name;
        int RollNo;
        Double Percentage;
        final String Schoolname = "MGRA";

        // DEFAULT CONSTRUCTORE
        public Students(){

    }

        // CONSTRUCTORE
        public Students(String naam, int roll,double percent){
            Name = naam;
            RollNo = roll;
            Percentage = percent;
        }

        public int getRollNo(){ // GETTERS
            return RollNo;
        }


        public void setRollNo(int Rollno){ // SETTERS
          this.RollNo = Rollno;
        }
    }


