package com.chaurasiamarriage.Firebase;

import android.content.Context;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public final class MemoryData {
    public static void saveData(String data, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput("dataa.txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void saveName(String data, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput("namee.txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void saveLastMsg(String data,String chatkey, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput(chatkey+".txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.write(chatkey.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void savePic(String data, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput("picc.txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void saveVerified(String data, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput("verifiedd.txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void saveMembership(String data, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput("membershipp.txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void saveEpin(String data, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput("epinn.txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void saveNameVisiblity(String data, Context context){
        try{
            FileOutputStream fileOutputStream = context.openFileOutput("namevisiblity.txt",Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static String getData(Context context){
        String data = "";
        try{
            FileInputStream fis = context.openFileInput("dataa.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }

    public static String getName(Context context){
        String data = "";
        try{
            FileInputStream fis = context.openFileInput("namee.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }

    public static String getPic(Context context){
        String data = "";
        try{
            FileInputStream fis = context.openFileInput("picc.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }

    public static String getVerified(Context context){
        String data = "";
        try{
            FileInputStream fis = context.openFileInput("verifiedd.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }

    public static String getMembership(Context context){
        String data = "";
        try{
            FileInputStream fis = context.openFileInput("membershipp.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }

    public static String getEpin(Context context){
        String data = "";
        try{
            FileInputStream fis = context.openFileInput("epinn.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }

    public static String getNameVisiblity(Context context){
        String data = "";
        try{
            FileInputStream fis = context.openFileInput("namevisiblity.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }

    public static String getLstMsg(Context context, String chatkey){
        String data = "0";
        try{
            FileInputStream fis = context.openFileInput(chatkey+".txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = bufferedReader.readLine())!=null){
                sb.append(line);
            }
            data = sb.toString();
        }catch (IOException e){
            e.printStackTrace();
        }
        return data;
    }
}

