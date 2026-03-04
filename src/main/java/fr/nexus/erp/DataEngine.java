package fr.nexus.erp;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SaveMode;
import org.apache.spark.sql.SparkSession;

import java.util.Properties;

public class DataEngine {

    public static void runPipeline() {

        System.setProperty("hadoop.home.dir", "C:\\Hadoop\\hadoop-3.3.6");
        System.load("C:\\Hadoop\\hadoop-3.3.6\\bin\\hadoop.dll");

        SparkSession spark = SparkSession.builder()
                .appName("Nexus ERP Pipeline")
                .config("spark.master", "local[*]")
                .getOrCreate();

        String url ="jdbc:mysql://localhost:3306/nexus_erp";
        String user ="root";
        String password ="";

        Properties connectionProp = new Properties();
        connectionProp.put("user", user);
        connectionProp.put("password", password);
        connectionProp.put("driver" , "com.mysql.cj.jdbc.Driver");

        System.out.println("================================");
        System.out.println("CONNEXION MY SQL : ");
        System.out.println("================================");


        Dataset<Row> dfMySQL = spark.read().jdbc(url, "server_logs", connectionProp);


        dfMySQL.printSchema();
        dfMySQL.show();

        System.out.println("================================");
        System.out.println("ETAPE MAP: ");
        System.out.println("================================");

        Dataset<Row> dfMap = dfMySQL
                .select("nom_serv", "region_serv", "statut_serv")
                .filter(dfMySQL.col("region_serv").isNotNull());

        dfMap.show(5);

        System.out.println("================================");
        System.out.println("ETAPE REDUCE ET SHUFFLE");
        System.out.println("================================");

        Dataset<Row> dfReduce =dfMap.orderBy("region_serv", "nom_serv");

        dfReduce.show(5);

        Dataset<Row> dfTransform = dfMySQL.select( "nom_serv", "region_serv", "statut_serv");

        System.out.println("================================");
        System.out.println("EXPORTATION DE LA DATA : ");
        System.out.println("================================");

        String cheminExportJSON = "export_user_json";
        dfTransform.write().mode(SaveMode.Overwrite).json(cheminExportJSON);

        System.out.println("Export realiser : " + cheminExportJSON);

        spark.stop();

    }
}
