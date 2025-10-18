package edu.udenar;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.io.Text;

import java.io.IOException;


/*
*   input --> es la Salida del mapper <hola, 1>
*   output --> sale el conteo de la palabra <hola, 12>, existen 12 holas en el texto
* */
public class WCReducer extends Reducer<Text, IntWritable, Text, IntWritable> {

    @Override
    public void reduce(Text key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException{
        int cont = 0;
        for(IntWritable value1 : values){
            cont += value1.get();
        }
        context.write(new Text(key), new IntWritable(cont));
    }
}
