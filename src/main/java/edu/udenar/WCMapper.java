package edu.udenar;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

/*
    key-value { input --> key-value <LongWritable, Text>
                output --> key-value <IntWritable, Text>
* */
public class WCMapper extends Mapper<LongWritable, Text,Text, IntWritable> {

    @Override
    public void map(LongWritable key, Text value, Context context ) throws IOException, InterruptedException {
        String line  = value.toString();
        for(String word : line.split(" ")){
            if(word.length() > 0){
                /* <hola, 1> */
                context.write(new Text(word), new IntWritable(1));
            }
        }
    }
}
