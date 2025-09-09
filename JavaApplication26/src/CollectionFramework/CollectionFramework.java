//package CollectionFramework;
//
//import java.util.*;
//public class CollectionFramework {
//    public static void main(String args[]){
//    
////        Map<Integer,String> hmap = new HashMap<>();
////        hmap.put(1,"prithviraj");
////        int a = 1;
////        String name = hmap.get(a);
////        System.out.println(name);
//
//             Map<String,HashMap<Integer,String>> uni = new HashMap<>();
//             HashMap<Integer,String> facultyOfX = new HashMap<>();
//             facultyOfX.put(1,"Technology");
//             facultyOfX.put(2,"Dental");
//             facultyOfX.put(3,"Pharmacy");
//             
//             uni.put("DDU",facultyOfX);
//             
//             
//              Map<String,HashMap<Integer,String>> facultyDetails = new HashMap<>();
//              HashMap<Integer,String> informationTech = new HashMap<>();
//              informationTech.put(1,"Sem1");
//              informationTech.put(2,"Sem2");
//              informationTech.put(3,"Sem3");
//              informationTech.put(4,"Sem4");
//              facultyDetails.put("Technology",informationTech);
//              
//              Map<String,HashMap<Integer,String>> stdSem = new HashMap<>();
//              HashMap<Integer,String> Stdname= new HashMap<>();
//              Stdname.put(1,"prithviraj");
//              stdSem.put("Sem4",Stdname);
//              
//              System.out.println(uni);
//              System.out.println(facultyDetails);
//              System.out.println(stdSem);
//            
//    }
//    
//}
//
//





package CollectionFramework;

import java.util.*;

public class CollectionFramework {
    public static void main(String args[]) {

        // University -> Faculty ID -> Faculty Name
        Map<String, HashMap<Integer, String>> uni = new HashMap<>();
        HashMap<Integer, String> facultyOfX = new HashMap<>();
        facultyOfX.put(1, "Technology");
        facultyOfX.put(2, "Dental");
        facultyOfX.put(3, "Pharmacy");
        uni.put("DDU", facultyOfX);

        // Faculty Name -> Semester ID -> Semester Name
        Map<String, HashMap<Integer, String>> facultyDetails = new HashMap<>();
        HashMap<Integer, String> informationTech = new HashMap<>();
        informationTech.put(1, "Sem1");
        informationTech.put(2, "Sem2");
        informationTech.put(3, "Sem3");
        informationTech.put(4, "Sem4");
        facultyDetails.put("Technology", informationTech);

        // Semester Name -> Student ID -> Student Name
        Map<String, HashMap<Integer, String>> stdSem = new HashMap<>();
        HashMap<Integer, String> Stdname = new HashMap<>();
        Stdname.put(1, "prithviraj");
        stdSem.put("Sem4", Stdname);

        // Print original data
        System.out.println("Universities: " + uni);
        System.out.println("Faculty Details: " + facultyDetails);
        System.out.println("Students by Semester: " + stdSem);

        // Search student and print details
        String searchName = "prithviraj";
        findStudentDetails(searchName, uni, facultyDetails, stdSem);
    }

    public static void findStudentDetails(String studentName,
                                          Map<String, HashMap<Integer, String>> uni,
                                          Map<String, HashMap<Integer, String>> facultyDetails,
                                          Map<String, HashMap<Integer, String>> stdSem) {
        boolean found = false;

        // Iterate over universities
        for (String university : uni.keySet()) {
            HashMap<Integer, String> faculties = uni.get(university);

            // Iterate faculties inside university
            for (Integer facultyId : faculties.keySet()) {
                String facultyName = faculties.get(facultyId);

                // Get semesters for this faculty
                HashMap<Integer, String> semesters = facultyDetails.get(facultyName);
                if (semesters == null) continue;

                // Iterate semesters
                for (Integer semesterId : semesters.keySet()) {
                    String semesterName = semesters.get(semesterId);

                    // Get students in this semester
                    HashMap<Integer, String> studentsInSem = stdSem.get(semesterName);
                    if (studentsInSem == null) continue;

                    // Check if student exists in this semester
                    for (String stdName : studentsInSem.values()) {
                        if (stdName.equalsIgnoreCase(studentName)) {
                            System.out.println("Student '" + studentName + "' found:");
                            System.out.println("University: " + university);
                            System.out.println("Faculty: " + facultyName);
                            System.out.println("Semester: " + semesterName);
                            found = true;
                        }
                    }
                }
            }
        }
        if (!found) {
            System.out.println("Student '" + studentName + "' not found in records.");
        }
    }
}


