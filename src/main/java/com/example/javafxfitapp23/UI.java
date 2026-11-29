package com.example.javafxfitapp23;
import javafx.geometry.Insets;
import javafx.scene.effect.BlendMode;
import javafx.geometry.Pos;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.application.Application;
import javafx.geometry.HPos;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.scene.control.Label;
import java.time.format.DateTimeFormatter;
import java.util.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class UI extends Application {
    Data data = new Data(0, 0, 0.0);
    private Map<String,String> users=new HashMap<>();
    String cuser;
    TextField rusername = new TextField();
    TextField lusername = new TextField();
    Label rus=new Label("Username");
    Label lus=new Label("Username");
    TextField rpassword = new TextField();
    TextField lpassword = new TextField();
    Label rp=new Label("Password");
    Label lp=new Label("Password");
    TextField stepsgoal = new TextField();
    Label sg1=new Label("Stepsgoal");
    TextField caloriesgoal = new TextField();
    Label cg1=new Label("CaloriesGoal");
    TextField email=new TextField();
    Label e1=new Label("Email");

    Label welcome = new Label("Welcome.Ready to be the guy of the good health?");
    double stepsgoal3=1,calgoal3=1;
    double remsteps=1,remcal=1,remsleep=1;
    TextField password = new TextField();
    Button login = new Button("Login");
    Button register = new Button("Register");
    Button submit=new Button("Submit");
    Button diagramstep=new Button("7-ημερη αναλυση βημάτων");
    Button diagramcal=new Button("7-ημερη αναλυση θερμίδων");
    Button diagramm=new Button("7-ημερη αναλυση ωρών ύπνου");

    ProgressBar stepbar = new ProgressBar();
    ProgressBar caloriesbar = new ProgressBar();
    ProgressBar hrbar = new ProgressBar();
    public  int  stepdaily=0;
    public  int calaily=0;
    public  int  sleepdaily=0;
    Button back=new Button("Back");



    Label cr = new Label();
    Label hrr = new Label();
    Label sr = new Label();
    public static void main(String[] args) {
        launch(args);
    }
    //συνάρτηση η οποία εμφανίζει το παράθυρο στο οποίο ο χρήστης βάζει τα στοιχεία του(βήματα,θερμίδες,ώρες ύπνου),διαγράφει το λογαριασμό του εφόσον το επιθυμεί και πραγματοποιεί έξοδο
    @Override
    public void start(Stage primaryStage) {

        //περιπτωση επιτυχους εισοδου

        Label label = new Label("Πάτησε το κουμπί για να βάλεις βήματα");

        Label cm = new Label();
        cm.setText("");

        Label Time = new Label();
        Time.setFont(new Font("Arial", 40));
        DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm");
        Timeline c = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            LocalTime ct = LocalTime.now();
            Time.setText(ct.format(f));
        }));
        c.setCycleCount(Animation.INDEFINITE);
        c.play();
        Button deleteuser=new Button("Delete your Account");
        Button btn = new Button("Εισαγωγή βημάτων");
        Label welcome = new Label("Welcome");
        welcome.setFont(new Font("Arial", 40));
        Button sb = new Button("Εισαγωγή");
        Button cb = new Button("Εισαγωγή");
        Button hrb = new Button("Εισαγωγή");
        Label stepl = new Label("Βήματα \uD83D\uDC5F");
        stepl.getStyleClass().add("section-label");
        stepl.setFont(new Font("Arial", 20));
        Label cl = new Label("Θερρμίδες \uD83D\uDD25 ");
        cl.getStyleClass().add("section-label");
        cl.setFont(new Font("Arial", 20));
        Label hrl = new Label("Ώρες Ύπνου \uD83C\uDF19 ");
        hrl.getStyleClass().add("section-label");
        hrl.setFont(new Font("Arial", 20));
        Stage diagrstep=new Stage();
        Stage diagrcal=new Stage();
        Stage diagrsl=new Stage();


        try {
            BufferedReader taytopoihsh=new BufferedReader(new FileReader("registries.txt"));
            String l;

            while ((l = taytopoihsh.readLine()) != null) {
                String[] ko = l.split(",");
                String userf = ko[0];
                if (userf.equals(cuser)){
                    stepsgoal3=Integer.parseInt(ko[2]);
                    calgoal3=Integer.parseInt(ko[3]);
                }
            }
            taytopoihsh.close();
        }catch (IOException o){
            o.printStackTrace();
        }

        // double finalStepsgoal = stepsgoal3;
        //System.out.println(stepsgoal3+calgoal3);
        diagramstep.setOnAction(z->{

            String l;
            try {
                BufferedReader stepread=new BufferedReader(new FileReader("daily.txt"));
                List<String[]> stepslist = new ArrayList<>();
                while ((l = stepread.readLine()) != null) {
                    String[] ko = l.split(",");
                    String userd = ko[0];
                    String stepsd = ko[1];
                    String veruser=lusername.getText().trim();
                    if ( userd.equals(cuser)){
                        stepslist.add(new String[] {ko[4],ko[1]});
                    }


                }
                stepslist.sort(Comparator.comparing(e->LocalDate.parse(e[0])));
                int begin=Math.max(stepslist.size()-7,0);
                List<String[]> seven=stepslist.subList(begin,stepslist.size());
                stepread.close();
                diagrstep.setTitle("7-ήμερη ανάλυση βημάτων");
                CategoryAxis day=new CategoryAxis();
                day.setLabel("Ημέρα");
                NumberAxis datsteps=new NumberAxis();
                datsteps.setAutoRanging(false);
                datsteps.setLowerBound(0);
                datsteps.setUpperBound(stepsgoal3);
                datsteps.setTickUnit(stepsgoal3/10);
                datsteps.setLabel("Βήματα");

                BarChart<String,Number> s=new BarChart<>(day,datsteps);
                s.getStyleClass().add("chart-steps");
                s.setTitle("Ανάλυση Βημάτων");
                XYChart.Series<String,Number> se=new XYChart.Series<>();
                for(int i=0; i<seven.size(); i++){
                    String hmer=seven.get(i)[0];
                    int bhm=Integer.parseInt(seven.get(i)[1]);
                    se.getData().add(new XYChart.Data<>(hmer,bhm));
                }
                s.getData().add(se);
                VBox v=new VBox(s);
                Stage sc=new Stage();
                sc.setScene(new Scene(v,1000,1000));
                sc.getScene().getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
                sc.getIcons().add(new Image(getClass().getResource("/icon.png").toExternalForm()));
                sc.show();


            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        diagramcal.setOnAction(z->{

            String l;
            try {
                BufferedReader calread=new BufferedReader(new FileReader("daily.txt"));
                List<String[]> callist = new ArrayList<>();
                while ((l = calread.readLine()) != null) {
                    String[] ko3 = l.split(",");
                    String userd = ko3[0];
                    String cald = ko3[2];
                    String veruser=lusername.getText().trim();
                    if ( userd.equals(cuser)){
                        callist.add(new String[] {ko3[4],ko3[2]});
                    }


                }
                callist.sort(Comparator.comparing(e->LocalDate.parse(e[0])));
                int begin3=Math.max(callist.size()-7,0);
                List<String[]> seven3=callist.subList(begin3,callist.size());
                calread.close();
                diagrcal.setTitle("7-ήμερη ανάλυση θερμίδων");
                CategoryAxis day3=new CategoryAxis();
                day3.setLabel("Ημέρα");
                NumberAxis datcal=new NumberAxis();
                datcal.setAutoRanging(false);
                datcal.setLowerBound(0);
                datcal.setUpperBound(calgoal3);
                datcal.setTickUnit(calgoal3/10);
                datcal.setLabel("Θερμίδες");

                BarChart<String,Number> s=new BarChart<>(day3,datcal);
                s.getStyleClass().add("chart-cal");
                s.setTitle("Ανάλυση Θερμίδων");
                XYChart.Series<String,Number> se=new XYChart.Series<>();
                for(int i=0; i<seven3.size(); i++){
                    String hmer=seven3.get(i)[0];
                    int bhm=Integer.parseInt(seven3.get(i)[1]);
                    se.getData().add(new XYChart.Data<>(hmer,bhm));
                }
                s.getData().add(se);
                VBox v=new VBox(s);
                Stage sc=new Stage();
                sc.setScene(new Scene(v,1000,1000));
                sc.getScene().getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
                sc.getIcons().add(new Image(getClass().getResource("/icon.png").toExternalForm()));
                sc.show();


            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        diagramm.setOnAction(z->{

            String l;
            try {
                BufferedReader slread=new BufferedReader(new FileReader("daily.txt"));
                List<String[]> sllist = new ArrayList<>();
                while ((l = slread.readLine()) != null) {
                    String[] ko1 = l.split(",");
                    String userd = ko1[0];
                    String sld = ko1[3];
                    String veruser=lusername.getText().trim();
                    if ( userd.equals(cuser)){
                        sllist.add(new String[] {ko1[4],ko1[3]});
                    }


                }
                sllist.sort(Comparator.comparing(e->LocalDate.parse(e[0])));
                int begin4=Math.max(sllist.size()-7,0);
                List<String[]> seven2=sllist.subList(begin4,sllist.size());
                slread.close();
                diagrsl.setTitle("7-ήμερη ανάλυση βημάτων");
                CategoryAxis day=new CategoryAxis();
                day.setLabel("Ημέρα");
                NumberAxis datsl=new NumberAxis();
                datsl.setAutoRanging(false);
                datsl.setLowerBound(0);
                datsl.setUpperBound(9);
                datsl.setTickUnit(1);
                datsl.setLabel("Ώρες Ύπνου");
                BarChart<String,Number> s2=new BarChart<>(day,datsl);
                s2.getStyleClass().add("chart-sleep");
                s2.setTitle("Ανάλυση Ωρών Ύπνου");
                XYChart.Series<String,Number> se4=new XYChart.Series<>();
                for(int i=0; i<seven2.size(); i++){
                    String hmer=seven2.get(i)[0];
                    int bhm=Integer.parseInt(seven2.get(i)[1]);
                    se4.getData().add(new XYChart.Data<>(hmer,bhm));
                }
                s2.getData().add(se4);
                VBox v1=new VBox(s2);
                Stage sc2=new Stage();
                sc2.setScene(new Scene(v1,1000,1000));
                sc2.getScene().getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
                sc2.getIcons().add(new Image(getClass().getResource("/icon.png").toExternalForm()));
                sc2.show();


            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        sb.setOnAction(e -> {
            // final double stoxosbhm= finalStepsgoal;
            while (true) {
                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("Εισαγωγή");
                dialog.setHeaderText("Δώσε τον αριθμό βημάτων");
                dialog.setContentText("Βήματα:");


                Optional<String> result = dialog.showAndWait();
                if (result.isPresent()) {
                    String input = result.get();
                    try {
                        int steps2 = Integer.parseInt(input);
                        if (steps2 < 0) {
                            Alert minus = new Alert(Alert.AlertType.ERROR);
                            minus.setTitle("Μη έγκυρη είσοδος");
                            minus.setHeaderText(null);
                            minus.setContentText("Aρνητικός Αριθμός.Ξαναπροσπάθησε");
                            minus.showAndWait();
                            continue;
                        }
                        data.setSteps(steps2);
                        stepdaily=steps2;
                        sr.setText("" + steps2);

                        double stepprogress = (double)steps2 /stepsgoal3;
                        stepbar.setProgress(stepprogress);
                        if (stepprogress < 0.31) {
                            stepbar.setStyle("-fx-accent: red;");
                        } else if (stepprogress <= 0.70) {
                            stepbar.setStyle("-fx-accent: yellow;");
                        } else {
                            stepbar.setStyle("-fx-accent: green;");
                        }
                        break;

                    } catch (NumberFormatException ex) {
                        Alert wrong = new Alert(Alert.AlertType.ERROR);
                        wrong.setTitle("Μη έγκυρη είσοδος");
                        wrong.setHeaderText(null);
                        wrong.setContentText("Λαθος εισοδος.Ξαναπροσπάθησε");
                        wrong.showAndWait();
                    }

                } else {
                    break;
                }
            }

            sb.setText("Ενημέρωση");

        });
        sr.setFont(new Font("Arial", 50));
        //CALORIES

        // double finalCalgoal = calgoal3;
        cb.setOnAction(e -> {
            //  final double stoxoscal= finalCalgoal;
            while (true) {
                TextInputDialog dialogc = new TextInputDialog();
                dialogc.setTitle("Εισαγωγή");
                dialogc.setHeaderText("Δώσε τον αριθμό θερμίδων");
                dialogc.setContentText("Θερμίδες:");


                Optional<String> resultc = dialogc.showAndWait();
                if (resultc.isPresent()) {
                    String inputcal = resultc.get();
                    try {
                        int calories2 = Integer.parseInt(inputcal);
                        if (calories2 < 0) {
                            Alert minusc = new Alert(Alert.AlertType.ERROR);
                            minusc.setTitle("Μη έγκυρη είσοδος");
                            minusc.setHeaderText(null);
                            minusc.setContentText("Aρνητικός Αριθμός.Ξαναπροσπάθησε");
                            minusc.showAndWait();
                            continue;
                        }
                        data.setCalories(calories2);
                        calaily=calories2;
                        cr.setText("" + calories2);
                        double caloriesprogress = (double)calories2 / calgoal3;
                        caloriesbar.setProgress(caloriesprogress);
                        if (caloriesprogress < 0.31) {
                            caloriesbar.setStyle("-fx-accent: red;");
                        } else if (caloriesprogress <= 0.70) {
                            caloriesbar.setStyle("-fx-accent: yellow;");
                        } else {
                            caloriesbar.setStyle("-fx-accent: green;");
                        }
                        break;

                    } catch (NumberFormatException ex) {
                        Alert wrongcal = new Alert(Alert.AlertType.ERROR);
                        wrongcal.setTitle("Μη έγκυρη είσοδος");
                        wrongcal.setHeaderText(null);
                        wrongcal.setContentText("Λαθος εισοδος.Ξαναπροσπάθησε");
                        wrongcal.showAndWait();
                    }

                } else {
                    break;
                }
            }

            cb.setText("Ενημέρωση");


        });

        ArrayList<String> fileupdated=new ArrayList<>();
        ArrayList<String> fileupdated2=new ArrayList<>();
        deleteuser.setOnAction(k ->{
            try {


                BufferedReader read = new BufferedReader(new FileReader("registries.txt"));
                String l;

                while ((l = read.readLine()) != null) {
                    String[] ko = l.split(",");
                    String userf = ko[0];

                    if (!userf.equals(lusername.getText().trim())) {
                        fileupdated.add(l);
                    }

                }
                read.close();
            }catch (IOException w){
                w.printStackTrace();
            }
            try {
                BufferedWriter registries=new BufferedWriter((new FileWriter("registries.txt")));
                for (String l:fileupdated){
                    registries.write(l);
                    registries.write("\n");
                }
                registries.close();
            }catch (IOException r){
                r.printStackTrace();
            }


            try {


                BufferedReader read = new BufferedReader(new FileReader("daily.txt"));
                String l;

                while ((l = read.readLine()) != null) {
                    String[] ko = l.split(",");
                    String userf = ko[0];

                    if (!userf.equals(lusername.getText().trim())) {
                        fileupdated2.add(l);
                    }

                }
                read.close();
            }catch (IOException w){
                w.printStackTrace();
            }
            try {
                BufferedWriter registries=new BufferedWriter((new FileWriter("daily.txt")));
                for (String l:fileupdated2){
                    registries.write(l);
                    registries.write("\n");
                }
                registries.close();
            }catch (IOException r){
                r.printStackTrace();
            }

            Alert Congragts = new Alert(Alert.AlertType.CONFIRMATION);
            Congragts.setTitle("Διαγραφή λογαριασμού");
            Congragts.setHeaderText(null);
            Congragts.setContentText("Ο λογαριασμός σου έχει διαγραφεί.Λυπούμαστε που φεύγεις");
            Congragts.showAndWait();
            primaryStage.setScene(login.getScene());
            primaryStage.show();

        });
        //Slepp hours
        hrb.setOnAction(e -> {
            while (true) {
                TextInputDialog dialoghr = new TextInputDialog();
                dialoghr.setTitle("Εισαγωγή");
                dialoghr.setHeaderText("Δώσε τις ώρες ύπνου");
                dialoghr.setContentText("Ώρες Ύπνου:");


                Optional<String> resulthr = dialoghr.showAndWait();
                if (resulthr.isPresent()) {
                    String inputhr = resulthr.get();
                    try {
                        int hr2 = Integer.parseInt(inputhr);
                        if (hr2 < 0) {
                            Alert minush = new Alert(Alert.AlertType.ERROR);
                            minush.setTitle("Μη έγκυρη είσοδος");
                            minush.setHeaderText(null);
                            minush.setContentText("Aρνητικός Αριθμός.Ξαναπροσπάθησε");
                            minush.showAndWait();
                            continue;
                        }
                        data.setHeartrate(hr2);
                        sleepdaily=hr2;
                        hrr.setText("" + hr2);
                        double hrproggress = Math.min(hr2 / 9.0, 1.0);
                        hrbar.setProgress(hrproggress);
                        if (hr2 >= 6 &&hr2<8.0) {
                            hrbar.setStyle("-fx-accent: orange;");
                        } else if (hr2 >= 8.0) {
                            hrbar.setStyle("-fx-accent: green;");
                        } else {
                            hrbar.setStyle("-fx-accent: red;");



                        }

                        break;

                    } catch (NumberFormatException ex) {
                        Alert wronghr = new Alert(Alert.AlertType.ERROR);
                        wronghr.setTitle("Μη έγκυρη είσοδος");
                        wronghr.setHeaderText(null);
                        wronghr.setContentText("Λαθος εισοδος.Ξαναπροσπάθησε");
                        wronghr.showAndWait();
                    }



                } else {
                    break;
                }
            }

            hrb.setText("Ενημέρωση");


        });
        Button changegoals=new Button("Change Goals");




        sr.setFont(new Font("Arial", 50));
        cr.setFont(new Font("Arial", 50));
        hrr.setFont(new Font("Arial", 50));
        GridPane s1 = new GridPane();
        // s1.add(welcome, 0, 0);
        s1.add(stepl, 0, 1);
        s1.add(sr, 0, 2);
        s1.add(stepbar, 0, 3);
        s1.add(sb, 0, 4);
        s1.add(diagramstep,2,4);
        s1.add(diagramcal,2,8);
        s1.add(diagramm,2,12);
        s1.add(cl, 0, 5);
        s1.add(cr, 0, 6);
        s1.add(caloriesbar, 0, 7);
        s1.add(cb, 0, 8);
        s1.add(hrl, 0, 9);
        s1.add(hrr, 0, 10);
        s1.add(hrbar, 0, 11);
        s1.add(hrb, 0, 12);
        s1.add(changegoals,0,15);
        s1.add(cm, 0, 13);
       // s1.add(Time, 13, 0);
//        s1.setGridLinesVisible(true);


        s1.getStyleClass().add("main-grid");
        s1.setMaxWidth(Double.MAX_VALUE);
        StackPane s1Card = new StackPane(s1);
        s1Card.getStyleClass().addAll("card", "card-wide");
        StackPane s1Page = new StackPane(s1Card);
        s1Page.getStyleClass().add("page");

        Scene scene = new Scene(s1Page, 1000, 1000);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        login(primaryStage, scene);
        primaryStage.setTitle("Fitness App");
        primaryStage.getIcons().add(new Image(getClass().getResource("/icon.png").toExternalForm()));
        Button Logout=new Button("Logout");
        Logout.setOnAction(actionEvent ->{
            List<String> alllinesd = new ArrayList<>();
            boolean entry = false;
            String l3;
            try {
                BufferedReader read2 = new BufferedReader(new FileReader("daily.txt"));


                while ((l3 = read2.readLine()) != null) {
                    String[] ko = l3.split(",");
                    String userd = ko[0];
                    String date = ko[4];
                    String us = lusername.getText().trim();
                    LocalDate dat = LocalDate.now();
                    String datet = dat.toString();
                    if (userd.equals(cuser) && date.equals(datet)) {
                        String newl=cuser+","+stepdaily+","+calaily+","+sleepdaily+","+date;
                        alllinesd.add(newl);
                        entry=true;
                    }
                    else {
                        alllinesd.add(l3);
                    }

                }
                if(entry==false){
                    String newl=cuser+","+stepdaily+","+calaily+","+sleepdaily+","+LocalDate.now();
                    alllinesd.add(newl);
                }
                try {
                    BufferedWriter writetochange = new BufferedWriter(new FileWriter("daily.txt"));
                    for (String line:alllinesd){
                        writetochange.write(line);
                        writetochange.newLine();
                    }
                    writetochange.close();
                }
                catch (IOException j){j.printStackTrace();}

            } catch (IOException e) {
                e.printStackTrace();
            }


            login(primaryStage, scene);
        });


        ColumnConstraints c0 = new ColumnConstraints();
        ColumnConstraints c1 = new ColumnConstraints();
        ColumnConstraints c2 = new ColumnConstraints();
        c2.setHgrow(Priority.ALWAYS);

        s1.getColumnConstraints().addAll(c0, c1, c2);


        HBox del=new HBox(deleteuser);
        del.setAlignment(Pos.CENTER_LEFT);
        s1.add(del,0,20);
        Region lout=new Region();
        GridPane.setVgrow(lout, Priority.ALWAYS);
        s1.add(lout,0,19);
        s1.add(Logout,2,20);
        s1.getColumnConstraints().get(2).setHgrow(Priority.ALWAYS);
        GridPane.setHalignment(Logout, HPos.RIGHT);
        GridPane.setMargin(Logout, new Insets(0, 10, 0, 0));
        //s1.add(Logout,2,20000);
        //primaryStage.setScene(scene);
        //primaryStage.show();
        changegoals.setOnAction(d->{
            back.setOnAction(actionEvent ->{
                primaryStage.setScene(scene);
            } );

            GridPane cg=new GridPane();
            cg.getStyleClass().add("main-grid");
            cg.add(back,0,0);
            cg.add(sg1,0,1);
            cg.add(stepsgoal,0,2);
            cg.add(cg1,0,3);
            cg.add(caloriesgoal,0,4);
            cg.add(submit,0,5);

            StackPane cgCard = new StackPane(cg);
            cgCard.getStyleClass().add("card");
            StackPane cgPage = new StackPane(cgCard);
            cgPage.getStyleClass().add("page");

            Scene change = new Scene(cgPage, 1000, 1000);
            change.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
            primaryStage.setTitle("Change goals");
            primaryStage.setScene(change);
            primaryStage.show();
            submit.setOnAction(o->{
                if (stepsgoal.getText().trim().isEmpty() || caloriesgoal.getText().trim().isEmpty()) {
                    Alert keno = new Alert(Alert.AlertType.ERROR);
                    keno.setTitle("Μη έγκυρη είσοδος");
                    keno.setHeaderText(null);
                    keno.setContentText("Υπάρχουν πεδία στην εγγγραφή που δεν έχουν συμπληρωθεί");
                    keno.showAndWait();
                    return;

                }
                try {
                    int steps = Integer.parseInt(stepsgoal.getText());
                    int calories = Integer.parseInt(caloriesgoal.getText());
                    if (steps < 0 || calories < 0) {
                        Alert minusr = new Alert(Alert.AlertType.ERROR);
                        minusr.setTitle("Μη έγκυρη είσοδος");
                        minusr.setHeaderText(null);
                        minusr.setContentText("Aρνητικός Αριθμός.Ξαναπροσπάθησε");
                        minusr.showAndWait();
                        return;
                    }

                } catch (NumberFormatException ex) {
                    Alert wronghr = new Alert(Alert.AlertType.ERROR);
                    wronghr.setTitle("Μη έγκυρη είσοδος");
                    wronghr.setHeaderText(null);
                    wronghr.setContentText("Λαθος εισοδος.Ξαναπροσπάθησε");
                    wronghr.showAndWait();
                    return;
                }
                List<String> alllines=new ArrayList<>();

                int newsteps=Integer.parseInt(stepsgoal.getText().trim());
                int newcal=Integer.parseInt(caloriesgoal.getText().trim());
                double newprogressteps=data.getSteps()/newsteps;
                stepbar.setProgress(newprogressteps);
                double newprogrescal=data.getCalories()/newcal;
                caloriesbar.setProgress(newprogrescal);
                if (newprogrescal < 0.31) {
                    caloriesbar.setStyle("-fx-accent: red;");
                } else if (newprogrescal <= 0.70) {
                    caloriesbar.setStyle("-fx-accent: yellow;");
                } else {
                    caloriesbar.setStyle("-fx-accent: green;");
                }
                if (newprogressteps < 0.31) {
                    stepbar.setStyle("-fx-accent: red;");
                } else if (newprogressteps <= 0.70) {
                    stepbar.setStyle("-fx-accent: yellow;");
                } else {
                    stepbar.setStyle("-fx-accent: green;");
                }


                try {
                    BufferedReader readtochange = new BufferedReader(new FileReader("registries.txt"));
                    String l;
                    while ((l = readtochange.readLine()) != null) {
                        String[] parts = l.split(",");
                        String username = parts[0];
                        String[] ko = l.split(",");
                        String userf = ko[0];

                        if (userf.equals(cuser)) {
                            String newl=userf+","+parts[1]+","+newsteps+","+newcal+","+ko[4];
                            alllines.add(newl);

                        }
                        else {
                            alllines.add(l);
                        }
                    }
                    readtochange.close();
                }catch (IOException y){
                    y.printStackTrace();
                }
                try {
                    BufferedWriter writetochange = new BufferedWriter(new FileWriter("registries.txt"));
                    for (String l :alllines){
                        writetochange.write(l);
                        writetochange.newLine();
                    }
                    writetochange.close();
                }
                catch (IOException j){j.printStackTrace();}

                Alert Congragts = new Alert(Alert.AlertType.CONFIRMATION);
                Congragts.setTitle("Συγχαρητήρια");
                Congragts.setHeaderText(null);
                Congragts.setContentText("Οι στόχοι ενημερώθηκαν");
                Congragts.showAndWait();

                primaryStage.setScene(scene);
            });


        });
    }


    //συναρτηση login
    //περιέχει το παράθυρο στο οποίο ο χρήστης πραγματοποιεί είσοδο στην εφαρμογή καθώς και την εγγραφή του σε αυτή

    public String login(Stage stage, Scene scene) {

        Label mnm=new Label("Δεν έχεις λογαριασμό?");
        GridPane p = new GridPane();
        p.getStyleClass().add("main-grid");
// p.add(welcome, 0, 0);
        p.add(lus, 0, 0);
        p.add(lusername, 0, 1);
        p.add(mnm,0,7);
        p.add(register, 0, 8);
        p.add(lp, 0, 4);
        p.add(lpassword, 0, 5);
        p.add(login, 0, 6);

        StackPane pCard = new StackPane(p);
        pCard.getStyleClass().add("card");
        StackPane pPage = new StackPane(pCard);
        pPage.getStyleClass().add("page");
        ImageView boy=new ImageView(new Image(getClass().getResource("/fitboy.jpg").toExternalForm()));
        boy.setFitHeight(180);
        boy.setPreserveRatio(true);
        boy.setBlendMode(BlendMode.MULTIPLY);
        StackPane.setAlignment(boy,Pos.CENTER_LEFT);
        StackPane.setMargin(boy,new Insets(0,0,0,40));

        ImageView girl=new ImageView(new Image(getClass().getResource("/fitgirl.jpg").toExternalForm()));
        girl.setFitHeight(180);
        girl.setPreserveRatio(true);
        girl.setBlendMode(BlendMode.MULTIPLY);
        StackPane.setAlignment(girl,Pos.CENTER_RIGHT);
        StackPane.setMargin(girl,new Insets(0,40,0,0));
        pPage.getChildren().addAll(boy,girl);

        Scene logi = new Scene(pPage, 1000, 1000);
        logi.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setTitle("Fitness App");
        stage.setScene(logi);
        stage.show();


        //οταν παταω εγγραφη
        back.setOnAction(actionEvent ->{
            stage.setScene(logi);
        } );
        register.setOnAction(actionEvent -> {

            GridPane re = new GridPane();
            re.getStyleClass().add("main-grid");
            re.add(back,0,0);
            re.add(rus,0,1);
            re.add(rusername,0,2);
            re.add(rp,0,3);
            re.add(rpassword,0,4);
            re.add(sg1,0,5);
            re.add(stepsgoal,0,6);
            re.add(cg1,0,7);
            re.add(caloriesgoal,0,8);
            re.add(e1,0,9);
            re.add(email,0,10);
            re.add(submit,0,11);

            StackPane reCard = new StackPane(re);
            reCard.getStyleClass().add("card");
            StackPane rePage = new StackPane(reCard);
            rePage.getStyleClass().add("page");

            Scene reg = new Scene(rePage, 1000, 1000);
            reg.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
            stage.setTitle("Register");
            stage.setScene(reg);
            stage.show();

            submit.setOnAction(action -> {
                try {

                    BufferedReader read = new BufferedReader(new FileReader("registries.txt"));


                    String l;
                    while ((l = read.readLine()) != null) {
                        String[] ko = l.split(",");
                        String userf = ko[0];

                        if (userf.equals(rusername.getText().trim())) {
                            Alert s = new Alert(Alert.AlertType.ERROR);
                            s.setTitle("Μη έγκυρη είσοδος");
                            s.setHeaderText(null);
                            s.setContentText("Το username που πληκτρολόγησες υπάρχει ήδη.Δοκίμασε κάτι άλλο");
                            s.showAndWait();
                            read.close();
                            return;
                        }

                    }
                    read.close();
                }catch (IOException t){
                    t.printStackTrace();
                }

                if (rusername.getText().trim().isEmpty() || rpassword.getText().trim().isEmpty() || stepsgoal.getText().trim().isEmpty() || caloriesgoal.getText().trim().isEmpty() || email.getText().trim().isEmpty()) {
                    Alert keno = new Alert(Alert.AlertType.ERROR);
                    keno.setTitle("Μη έγκυρη είσοδος");
                    keno.setHeaderText(null);
                    keno.setContentText("Υπάρχουν πεδία στην εγγγραφή που δεν έχουν συμπληρωθεί");

                    keno.showAndWait();
                    return;

                }
                try {
                    int steps = Integer.parseInt(stepsgoal.getText());
                    int calories = Integer.parseInt(caloriesgoal.getText());
                    if (steps < 0 || calories < 0) {
                        Alert minusr = new Alert(Alert.AlertType.ERROR);
                        minusr.setTitle("Μη έγκυρη είσοδος");
                        minusr.setHeaderText(null);
                        minusr.setContentText("Aρνητικός Αριθμός.Ξαναπροσπάθησε");
                        minusr.showAndWait();
                        return;
                    }

                } catch (NumberFormatException ex) {
                    Alert wronghr = new Alert(Alert.AlertType.ERROR);
                    wronghr.setTitle("Μη έγκυρη είσοδος");
                    wronghr.setHeaderText(null);
                    wronghr.setContentText("Λαθος εισοδος.Ξαναπροσπάθησε");
                    wronghr.showAndWait();
                    return;
                }
                if (email.getText().trim().matches("\\d+")||!email.getText().trim().contains("@")||!email.getText().trim().contains(".")){
                    Alert wronghr = new Alert(Alert.AlertType.ERROR);
                    wronghr.setTitle("Μη έγκυρη είσοδος");
                    wronghr.setHeaderText(null);
                    wronghr.setContentText("Το e-mail που πληκτρολόγησες δεν υπάρχει");
                    wronghr.showAndWait();
                    return;
                }
                try {
                    BufferedWriter registries=new BufferedWriter((new FileWriter("registries.txt",true)));
                    registries.write(rusername.getText());
                    registries.write(","+rpassword.getText().trim());
                    registries.write(","+stepsgoal.getText().trim());
                    registries.write(","+caloriesgoal.getText().trim());
                    registries.write(","+email.getText().trim());
                    registries.write("\n");
                    registries.close();
                }
                catch (IOException e){
                    e.printStackTrace();
                }
                Alert Congragts = new Alert(Alert.AlertType.CONFIRMATION);
                Congragts.setTitle("Συγχαρητήρια");
                Congragts.setHeaderText(null);
                Congragts.setContentText("Η εγγραφή σου ήταν επιτυχής");
                Congragts.showAndWait();
                stage.setScene(logi);

            });

        });

        //οταν παταω login
        login.setOnAction(actionEven -> {
            boolean f=false;
            LocalDate d=LocalDate.now();


            try {
                BufferedReader read = new BufferedReader(new FileReader("registries.txt"));


                String l;
                while ((l = read.readLine()) != null) {
                    String[] ko = l.split(",");
                    String userf = ko[0];
                    String pasf=ko[1];
                    String us = lusername.getText().trim();
                    String pa = lpassword.getText().trim();
                    if ((userf.equals(lusername.getText().trim()))&&(pasf.equals(lpassword.getText().trim()))) {
                        cuser=userf;
                        stepsgoal3=Integer.parseInt(ko[2]);
                        calgoal3=Integer.parseInt(ko[3]);
                        f=true;
                        break;

                    }



                }

                read.close();
                LocalDate today=LocalDate.now();


                if (f==true) {
                    boolean entrytoday=false;

                    stepdaily = 0;
                    calaily = 0;
                    sleepdaily = 0;

                    sr.setText("");
                    cr.setText("");
                    hrr.setText("");

                    stepbar.setProgress(0);
                    caloriesbar.setProgress(0);
                    hrbar.setProgress(0);


                    try{
                        BufferedReader readm = new BufferedReader(new FileReader("daily.txt"));
                        String l6;
                        String userd=lusername.getText().trim();
                        LocalDate dat = LocalDate.now();
                        String datet = dat.toString();
                        while ((l6=readm.readLine())!=null){
                            String[] ko = l6.split(",");
                            String userf = ko[0];
                            String date=ko[4];

                            if (userf.equals(userd)&& date.equals(datet)){
                                int stepsd = Integer.parseInt(ko[1]);
                                int cald = Integer.parseInt(ko[2]);
                                int slepd = Integer.parseInt(ko[3]);
                                stepdaily=stepsd;
                                calaily=cald;
                                sleepdaily=slepd;
                                double stepprogress = (double) stepsd / stepsgoal3;
                                stepbar.setProgress(stepprogress);
                                sr.setText("" + stepsd);
                                if (stepprogress < 0.31) {
                                    stepbar.setStyle("-fx-accent: red;");
                                } else if (stepprogress <= 0.70) {
                                    stepbar.setStyle("-fx-accent: yellow;");
                                } else {
                                    stepbar.setStyle("-fx-accent: green;");
                                }
                                double caloriesprogress = (double) cald / calgoal3;
                                caloriesbar.setProgress(caloriesprogress);
                                cr.setText(""+cald);
                                if (caloriesprogress < 0.31) {
                                    caloriesbar.setStyle("-fx-accent: red;");
                                } else if (caloriesprogress <= 0.70) {
                                    caloriesbar.setStyle("-fx-accent: yellow;");
                                } else {
                                    caloriesbar.setStyle("-fx-accent: green;");
                                }
                                double hrproggress = Math.min((double) slepd / 9, 1.0);
                                hrbar.setProgress(hrproggress);
                                hrr.setText(""+slepd);
                                if (slepd >= 6 && slepd < 8) {
                                    hrbar.setStyle("-fx-accent: orange;");
                                } else if (slepd >= 8) {
                                    hrbar.setStyle("-fx-accent: green;");
                                } else {
                                    hrbar.setStyle("-fx-accent: red;");


                                }
                                entrytoday=true;
                                break;
                            }




                        }
                        readm.close();
                        if(!entrytoday){
                            stepdaily = 0;
                            calaily = 0;
                            sleepdaily = 0;
                        }
                        stage.setScene(scene);
                    }
                    catch (IOException q){
                        q.printStackTrace();
                    }

                    //stage.setScene(scene);

                }
                else {
                    Alert s = new Alert(Alert.AlertType.ERROR);
                    s.setTitle("Μη έγκυρη είσοδος");
                    s.setHeaderText(null);
                    s.setContentText("Λάθος username ή password");
                    s.showAndWait();
                }
            }
            catch (IOException w){
                w.printStackTrace();
            }

            // System.out.println(us + pa);

        });
        return cuser;



    }

}



