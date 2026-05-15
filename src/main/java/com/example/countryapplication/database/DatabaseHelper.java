package com.example.countryapplication.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.countryapplication.classes.Curs;
import com.example.countryapplication.classes.Profesor;
import com.example.countryapplication.classes.Student;
import com.example.countryapplication.classes.User;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper
{

    private static final String DATABASE_NAME = "Elearning.db";
    private static final int DATABASE_VERSION = 3;
    private static final String TABLE_USERS = "users";
    private static final String TABLE_COURSES = "courses";
    private static final String TABLE_ENROLLMENTS = "enrollments";

    public DatabaseHelper(Context context)
    {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        //  Creare Tabel Useri
        String createUserTable = "CREATE TABLE " + TABLE_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nume TEXT, " +
                "prenume TEXT, " +
                "email TEXT UNIQUE, " +
                "parola TEXT, " +
                "type TEXT, " +
                "grupa TEXT, " +             // Stud
                "nr_matricol TEXT, " +
                "an_studiu INTEGER, " +
                "grad_didactic TEXT, " +     //  Prof
                "departament TEXT)";

        db.execSQL(createUserTable);

        // Creare Tabel Cursuri
        String createCourseTable = "CREATE TABLE " + TABLE_COURSES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titlu TEXT, " +
                "descriere TEXT, " +
                "categorie TEXT, " +
                "profesor_id INTEGER, " +
                "FOREIGN KEY(profesor_id) REFERENCES " + TABLE_USERS + "(id))";

        db.execSQL(createCourseTable);

        //  Creare Tabel Inrolari (Legatura Student <-> Curs)
        String createEnrollmentTable = "CREATE TABLE " + TABLE_ENROLLMENTS + " (" +
                "student_id INTEGER, " +
                "curs_id INTEGER, " +
                "PRIMARY KEY(student_id, curs_id), " +
                "FOREIGN KEY(student_id) REFERENCES " + TABLE_USERS + "(id), " +
                "FOREIGN KEY(curs_id) REFERENCES " + TABLE_COURSES + "(id))";

        db.execSQL(createEnrollmentTable);
        String createMaterialsTable = "CREATE TABLE materials (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titlu TEXT, " +
                "descriere TEXT, " +
                "curs_id INTEGER, " +
                "FOREIGN KEY(curs_id) REFERENCES " + TABLE_COURSES + "(id))";
        db.execSQL(createMaterialsTable);

        // Tabel Submisii
        String createSubmissions = "CREATE TABLE submissions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titlu TEXT, " +
                "descriere TEXT, " +
                "deadline TEXT, " +
                "curs_id INTEGER, " +
                "FOREIGN KEY(curs_id) REFERENCES courses(id))";
        db.execSQL(createSubmissions);

        // Tabel Note
        String createGrades = "CREATE TABLE grades (" +
                "student_id INTEGER, " +
                "submisie_id INTEGER, " +
                "nota TEXT, " +
                "feedback TEXT, " +
                "PRIMARY KEY (student_id, submisie_id), " +
                "FOREIGN KEY(student_id) REFERENCES users(id), " +
                "FOREIGN KEY(submisie_id) REFERENCES submissions(id))";
        db.execSQL(createGrades);
        // SEED DATA
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grad_didactic, departament) VALUES " +
                "('Popescu', 'Ion', 'ion.popescu@unitbv.ro', 'Unitbv.2026', 'PROFESOR', 'Prof. Dr.', 'Informatica')");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grad_didactic, departament) VALUES " +
                "('Marian', 'Andrei', 'andrei.marian@unitbv.ro', 'Unitbv.2026', 'PROFESOR', 'Conf. Dr.', 'Limbi Straine')");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grad_didactic, departament) VALUES " +
                "('Dumitrescu', 'Elena', 'elena.dumitrescu@unitbv.ro', 'Unitbv.2026', 'PROFESOR', 'Lector', 'Matematica')");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grad_didactic, departament) VALUES " +
                "('Radu', 'Camelia', 'camelia.radu@unitbv.ro', 'Unitbv.2026', 'PROFESOR', 'Prof. Dr.', 'Economie')");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grad_didactic, departament) VALUES " +
                "('Ionescu', 'Gheorghe', 'gheorghe.ionescu@unitbv.ro', 'Unitbv.2026', 'PROFESOR', 'Conf. Dr.', 'Electronica')");

        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Stan', 'Ana', 'ana.stan@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF221', 'M1001', 1)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Popa', 'Vlad', 'vlad.popa@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF221', 'M1002', 1)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Munteanu', 'Alex', 'alex.munteanu@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF222', 'M1003', 1)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Vasilescu', 'Ioana', 'ioana.vasilescu@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF321', 'M2001', 2)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Stoica', 'Diana', 'diana.stoica@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF321', 'M2002', 2)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Cojocaru', 'George', 'george.cojocaru@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF322', 'M2003', 2)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Preda', 'Raluca', 'raluca.preda@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF322', 'M2004', 2)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Stefan', 'Cristian', 'cristian.stefan@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF421', 'M3001', 3)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Florea', 'Andreea', 'andreea.florea@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF421', 'M3002', 3)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Diaconu', 'Paul', 'paul.diaconu@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF422', 'M3003', 3)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Nistor', 'Elena', 'elena.nistor@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF422', 'M3004', 3)");
        db.execSQL("INSERT INTO users (nume, prenume, email, parola, type, grupa, nr_matricol, an_studiu) VALUES " +
                "('Dobre', 'Mihai', 'mihai.dobre@student.unitbv.ro', 'Student.2026', 'STUDENT', '10LF422', 'M3005', 3)");

        // 1
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Programare Android', 'Dezvoltare aplicatii mobile native.', 'IT', 1)");
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Programare Java', 'Bazele limbajului Java si OOP.', 'IT', 1)");
        // 2
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Limba Engleza', 'Engleza tehnica pentru IT.', 'Limbi', 2)");
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Limba Germana', 'Curs intensiv pentru incepatori.', 'Limbi', 2)");
        // 3
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Analiza Matematica', 'Serii, siruri si calcul diferential.', 'Matematica', 3)");
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Algebra Liniara', 'Matrici, determinanti si spatii vectoriale.', 'Matematica', 3)");
        // 4
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Bazele Marketingului', 'Strategii de piata si promovare.', 'Economie', 4)");
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Management', 'Managementul resurselor umane.', 'Economie', 4)");
        // 5
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Circuite Digitale', 'Porti logice si sisteme binare.', 'Inginerie', 5)");
        db.execSQL("INSERT INTO courses (titlu, descriere, categorie, profesor_id) VALUES ('Arhitectura Calculatoarelor', 'Microprocesoare si memorii.', 'Inginerie', 5)");


        // Curs 1: Android
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('C1: Introducere', 'Istoria Android si Android Studio.', 1)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('C2: Layout-uri', 'ConstraintLayout si LinearLayout.', 1)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Proiect Calculator', 'Creati o aplicatie simpla de calcul.', '15/06/2026', 1)");

        // Curs 2: Java
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('C1: Sintaxa', 'Variabile, bucle si conditii.', 2)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('C2: Clase si Obiecte', 'Principii OOP in Java.', 2)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Tema OOP', 'Implementati o clasa Student si Profesor.', '20/05/2026', 2)");

        // Curs 3: Engleza
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Lesson 1: Tech Terms', 'Vocabulary for software engineering.', 3)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Lesson 2: Emails', 'How to write professional emails.', 3)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Essay', 'Write about your favorite technology.', '01/06/2026', 3)");

        // Curs 4: Germana
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Lektion 1: Begrüßung', 'Saluturile de baza.', 4)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Lektion 2: Zahlen', 'Numerele de la 1 la 100.', 4)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Hausaufgabe 1', 'Prezentati-va in germana.', '10/06/2026', 4)");

        // Curs 5: Analiza
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 1: Siruri', 'Limite de siruri.', 5)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 2: Derivate', 'Reguli de derivare.', 5)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Tema Derivate', 'Rezolvati fisa de exercitii 1.', '30/05/2026', 5)");

        // Curs 6: Algebra
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 1: Matrici', 'Operatii cu matrici.', 6)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 2: Determinanti', 'Calculul determinantilor.', 6)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Tema Matrici', 'Exercitiile 1-10 din manual.', '25/05/2026', 6)");

        // Curs 7: Marketing
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 1: Mixul de Marketing', 'Cei 4P.', 7)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 2: Promovarea', 'Canale de distributie.', 7)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Analiza SWOT', 'Faceti analiza SWOT a unei companii.', '12/06/2026', 7)");

        // Curs 8: Management
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 1: Leadership', 'Stiluri de conducere.', 8)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 2: Planificare', 'Strategii organizationale.', 8)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Plan de afaceri', 'Schițați un plan pentru un startup.', '22/06/2026', 8)");

        // Curs 9: Circuite
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 1: Binar', 'Sistemul de numeratie binar.', 9)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 2: Porti Logice', 'AND, OR, NOT.', 9)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Exercitii Logice', 'Simplificati functiile booleene.', '05/06/2026', 9)");

        // Curs 10: Arhitectura
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 1: CPU', 'Unitatea aritmetica si logica.', 10)");
        db.execSQL("INSERT INTO materials (titlu, descriere, curs_id) VALUES ('Curs 2: Memoria', 'RAM vs ROM.', 10)");
        db.execSQL("INSERT INTO submissions (titlu, descriere, deadline, curs_id) VALUES ('Referat', 'Evolutia procesoarelor Intel.', '18/06/2026', 10)");

        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (6, 1)");
        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (6, 2)");
        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (6, 3)");

        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (7, 1)");
        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (7, 2)");

        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (9, 5)");
        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (9, 6)");

        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (13, 9)");
        db.execSQL("INSERT INTO enrollments (student_id, curs_id) VALUES (13, 10)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {

        db.execSQL("DROP TABLE IF EXISTS materials");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ENROLLMENTS);
        db.execSQL("DROP TABLE IF EXISTS submissions");
        db.execSQL("DROP TABLE IF EXISTS grades");
        onCreate(db);
    }


    // Metoda  Login
    public User loginUser(String email, String parola)
    {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE email=? AND parola=?", new String[]{email, parola});

        if (cursor != null && cursor.moveToFirst())
        {
            String tip = cursor.getString(cursor.getColumnIndexOrThrow("type"));
            User user;

            //  obiectul corect in functie de tip
            if (tip.equals("STUDENT"))
            {
                user = new Student();
                ((Student)user).setGrupa(cursor.getString(cursor.getColumnIndexOrThrow("grupa")));
                ((Student)user).setNumarMatricol(cursor.getString(cursor.getColumnIndexOrThrow("nr_matricol")));
                ((Student)user).setAnStudiu(cursor.getInt(cursor.getColumnIndexOrThrow("an_studiu")));
            }
            else
            {
                user = new Profesor();
                ((Profesor)user).setGradDidactic(cursor.getString(cursor.getColumnIndexOrThrow("grad_didactic")));
                ((Profesor)user).setDepartament(cursor.getString(cursor.getColumnIndexOrThrow("departament")));
            }

            //  datele comune
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            user.setNume(cursor.getString(cursor.getColumnIndexOrThrow("nume")));
            user.setPrenume(cursor.getString(cursor.getColumnIndexOrThrow("prenume")));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
            user.setTipUtilizator(tip);

            cursor.close();
            return user;
        }

        if (cursor != null)
        {
            cursor.close();
        }

        return null;
    }
    // METODE SUBMISII

    public long addSubmission(String titlu, String descriere, String deadline, int cursId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titlu", titlu);
        values.put("descriere", descriere);
        values.put("deadline", deadline);
        values.put("curs_id", cursId);
        return db.insert("submissions", null, values);
    }
    public java.util.ArrayList<com.example.countryapplication.classes.Submisie> getSubmissionsForCourse(int courseId) {
        java.util.ArrayList<com.example.countryapplication.classes.Submisie> list = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        android.database.Cursor cursor = db.rawQuery("SELECT * FROM submissions WHERE curs_id = ?", new String[]{String.valueOf(courseId)});
        if (cursor.moveToFirst()) {
            do {
                com.example.countryapplication.classes.Submisie s = new com.example.countryapplication.classes.Submisie();
                s.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                s.setTitlu(cursor.getString(cursor.getColumnIndexOrThrow("titlu")));
                s.setDescriere(cursor.getString(cursor.getColumnIndexOrThrow("descriere")));
                s.setDeadline(cursor.getString(cursor.getColumnIndexOrThrow("deadline")));
                s.setCursId(cursor.getInt(cursor.getColumnIndexOrThrow("curs_id")));
                list.add(s);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
    // Metoda pentru a obtine toate cursurile
    public ArrayList<Curs> getAllCourses()
    {
        ArrayList<Curs> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();


        String query = "SELECT c.*, u.nume as profNume, u.prenume as profPrenume " +
                "FROM " + TABLE_COURSES + " c " +
                "JOIN " + TABLE_USERS + " u ON c.profesor_id = u.id";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst())
        {
            do
            {
                Curs curs = new Curs();

                curs.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                curs.setTitlu(cursor.getString(cursor.getColumnIndexOrThrow("titlu")));
                curs.setDescriere(cursor.getString(cursor.getColumnIndexOrThrow("descriere")));
                curs.setCategorie(cursor.getString(cursor.getColumnIndexOrThrow("categorie")));
                curs.setProfesorId(cursor.getInt(cursor.getColumnIndexOrThrow("profesor_id")));

             //numecompletprof
                String numeCompletProf = cursor.getString(cursor.getColumnIndexOrThrow("profNume")) + " " +
                        cursor.getString(cursor.getColumnIndexOrThrow("profPrenume"));
                curs.setNumeProfesor(numeCompletProf);

                list.add(curs);
            } while (cursor.moveToNext());
        }

        if (cursor != null)
        {
            cursor.close();
        }

        return list;
    }
    //  daca un student este deja inscris la un curs
    public boolean isStudentEnrolled(int studentId, int courseId)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ENROLLMENTS +
                        " WHERE student_id=? AND curs_id=?",
                new String[]{String.valueOf(studentId), String.valueOf(courseId)});

        boolean isEnrolled = false;
        if (cursor.getCount() > 0)
        {
            isEnrolled = true;
        }

        cursor.close();
        return isEnrolled;
    }

    // Inscrie un student
    public boolean enrollStudent(int studentId, int courseId)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("student_id", studentId);
        values.put("curs_id", courseId);

        long result = db.insert(TABLE_ENROLLMENTS, null, values);

        return result != -1;
    }
    public ArrayList<Curs> getEnrolledCourses(int studentId)
    {
        ArrayList<Curs> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();


        String query = "SELECT c.*, u.nume as profNume, u.prenume as profPrenume " +
                "FROM " + TABLE_COURSES + " c " +
                "JOIN " + TABLE_ENROLLMENTS + " e ON c.id = e.curs_id " +
                "JOIN " + TABLE_USERS + " u ON c.profesor_id = u.id " +
                "WHERE e.student_id = ?";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(studentId)});

        if (cursor.moveToFirst())
        {
            do
            {
                Curs curs = new Curs();
                curs.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                curs.setTitlu(cursor.getString(cursor.getColumnIndexOrThrow("titlu")));
                curs.setDescriere(cursor.getString(cursor.getColumnIndexOrThrow("descriere")));
                curs.setCategorie(cursor.getString(cursor.getColumnIndexOrThrow("categorie")));
                curs.setProfesorId(cursor.getInt(cursor.getColumnIndexOrThrow("profesor_id")));

                String numeCompletProf = cursor.getString(cursor.getColumnIndexOrThrow("profNume")) + " " +
                        cursor.getString(cursor.getColumnIndexOrThrow("profPrenume"));
                curs.setNumeProfesor(numeCompletProf);

                list.add(curs);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }
    //  Obtine lista de categorii distincte
    public ArrayList<String> getAllCategories()
    {
        ArrayList<String> categories = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT DISTINCT categorie FROM " + TABLE_COURSES, null);

        if (cursor.moveToFirst())
        {
            do
            {
                categories.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return categories;
    }

    // 2. Obtine lista de profesori -  User objects dar doar profesori
    public ArrayList<User> getAllProfessors()
    {
        ArrayList<User> professors = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE type='PROFESOR'", null);

        if (cursor.moveToFirst())
        {
            do
            {
                User prof = new User();
                prof.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                prof.setNume(cursor.getString(cursor.getColumnIndexOrThrow("nume")));
                prof.setPrenume(cursor.getString(cursor.getColumnIndexOrThrow("prenume")));
                professors.add(prof);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return professors;
    }

    // 3. Obtine cursurile filtrate
    public ArrayList<Curs> getFilteredCourses(String category, int professorId)
    {
        ArrayList<Curs> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        //  query dinamic
        StringBuilder queryBuilder = new StringBuilder();
        queryBuilder.append("SELECT c.*, u.nume as profNume, u.prenume as profPrenume FROM ")
                .append(TABLE_COURSES).append(" c ")
                .append("JOIN ").append(TABLE_USERS).append(" u ON c.profesor_id = u.id ")
                .append("WHERE 1=1 "); // 1=1 e un truc ca sa putem adauga "AND ..." usor

        ArrayList<String> args = new ArrayList<>();

        if (category != null && !category.equals("Toate"))
        {
            queryBuilder.append("AND c.categorie = ? ");
            args.add(category);
        }

        if (professorId != -1)
        {
            queryBuilder.append("AND c.profesor_id = ? ");
            args.add(String.valueOf(professorId));
        }

        Cursor cursor = db.rawQuery(queryBuilder.toString(), args.toArray(new String[0]));

        if (cursor.moveToFirst())
        {
            do
            {
                // logica de mapare din getAllCourses
                Curs curs = new Curs();
                curs.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                curs.setTitlu(cursor.getString(cursor.getColumnIndexOrThrow("titlu")));
                curs.setDescriere(cursor.getString(cursor.getColumnIndexOrThrow("descriere")));
                curs.setCategorie(cursor.getString(cursor.getColumnIndexOrThrow("categorie")));
                curs.setProfesorId(cursor.getInt(cursor.getColumnIndexOrThrow("profesor_id")));
                curs.setNumeProfesor(cursor.getString(cursor.getColumnIndexOrThrow("profNume")) + " " +
                        cursor.getString(cursor.getColumnIndexOrThrow("profPrenume")));
                list.add(curs);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
    // Sterge inscrierea unui student
    public void unenrollStudent(int studentId, int courseId)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        //  randul din tabela enrollments unde se potrivesc ambii ID
        db.delete(TABLE_ENROLLMENTS, "student_id=? AND curs_id=?",
                new String[]{String.valueOf(studentId), String.valueOf(courseId)});
    }
    public ArrayList<com.example.countryapplication.classes.Material> getMaterialsForCourse(int courseId)
    {
        ArrayList<com.example.countryapplication.classes.Material> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM materials WHERE curs_id = ?", new String[]{String.valueOf(courseId)});

        if (cursor.moveToFirst())
        {
            do
            {
                com.example.countryapplication.classes.Material mat = new com.example.countryapplication.classes.Material();
                mat.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                mat.setTitlu(cursor.getString(cursor.getColumnIndexOrThrow("titlu")));
                mat.setDescriere(cursor.getString(cursor.getColumnIndexOrThrow("descriere")));
                mat.setCursId(cursor.getInt(cursor.getColumnIndexOrThrow("curs_id")));
                list.add(mat);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // Adaugare curs nou (pentru profesori)
    public long addCourse(String titlu, String descriere, String categorie, int profesorId)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("titlu", titlu);
        values.put("descriere", descriere);
        values.put("categorie", categorie);
        values.put("profesor_id", profesorId);

        // Returneaza ID-ul noului curs sau -1 daca a esuat
        return db.insert(TABLE_COURSES, null, values);
    }
    // Stergere curs
    public void deleteCourse(int courseId)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        // Sterge intai dependintele (materiale si inrolari)
        db.delete("materials", "curs_id=?", new String[]{String.valueOf(courseId)});
        db.delete("enrollments", "curs_id=?", new String[]{String.valueOf(courseId)});

        // Sterg cursul
        db.delete(TABLE_COURSES, "id=?", new String[]{String.valueOf(courseId)});
    }

    // Actualizare curs existent
    public boolean updateCourse(int courseId, String titlu, String descriere, String categorie)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titlu", titlu);
        values.put("descriere", descriere);
        values.put("categorie", categorie);

        int rows = db.update(TABLE_COURSES, values, "id=?", new String[]{String.valueOf(courseId)});
        return rows > 0;
    }

    // Adaugare material nou
    public long addMaterial(String titlu, String descriere, int cursId)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("titlu", titlu);
        values.put("descriere", descriere);
        values.put("curs_id", cursId);

        return db.insert("materials", null, values);
    }
    // Salveaza nota (primeste direct valorile)
    public void saveGrade(int studentId, int submisieId, String nota, String feedback) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("student_id", studentId);
        values.put("submisie_id", submisieId);
        values.put("nota", nota);
        values.put("feedback", feedback);

        // Replace face update daca exista deja, sau insert daca nu
        db.replace("grades", null, values);
    }

    // Returneaza un String[] cu 2 elemente: {nota, feedback}.
    // Returneaza null daca nu exista nota.
    public String[] getGradeDetails(int studentId, int submisieId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] rezultate = null;

        Cursor cursor = db.rawQuery("SELECT nota, feedback FROM grades WHERE student_id=? AND submisie_id=?",
                new String[]{String.valueOf(studentId), String.valueOf(submisieId)});

        if (cursor.moveToFirst()) {
            rezultate = new String[2];
            rezultate[0] = cursor.getString(0); // Nota
            rezultate[1] = cursor.getString(1); // Feedback
        }
        cursor.close();
        return rezultate;
    }
    // Obtine toti studentii inscrisi la un anumit curs
    public ArrayList<User> getEnrolledStudents(int courseId) {
        ArrayList<User> students = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        //JOIN intre Users si Enrollments pt a lua doar studentii de la cursul resp
        String query = "SELECT u.* FROM " + TABLE_USERS + " u " +
                "JOIN " + TABLE_ENROLLMENTS + " e ON u.id = e.student_id " +
                "WHERE e.curs_id = ? AND u.type = 'STUDENT'";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(courseId)});

        if (cursor.moveToFirst()) {
            do {
                //logica de creare user din login  simplificata
                User student = new Student();
                student.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                student.setNume(cursor.getString(cursor.getColumnIndexOrThrow("nume")));
                student.setPrenume(cursor.getString(cursor.getColumnIndexOrThrow("prenume")));
                student.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));

                students.add(student);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return students;
    }
    // UPDATE & DELETE PENTRU MATERIALE
    public void updateMaterial(int id, String titlu, String descriere) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titlu", titlu);
        values.put("descriere", descriere);
        db.update("materials", values, "id=?", new String[]{String.valueOf(id)});
    }

    public void deleteMaterial(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("materials", "id=?", new String[]{String.valueOf(id)});
    }

    //  UPDATE & DELETE PENTRU SUBMISII
    public void updateSubmission(int id, String titlu, String descriere, String deadline) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titlu", titlu);
        values.put("descriere", descriere);
        values.put("deadline", deadline);
        db.update("submissions", values, "id=?", new String[]{String.valueOf(id)});
    }

    public void deleteSubmission(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("grades", "submisie_id=?", new String[]{String.valueOf(id)});
        db.delete("submissions", "id=?", new String[]{String.valueOf(id)});
    }
}