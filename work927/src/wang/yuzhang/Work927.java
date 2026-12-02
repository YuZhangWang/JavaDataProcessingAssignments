package wang.yuzhang;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/27 19:13
 * @link: https://www.yuzhang.wang/
 ***********************************/

import java.io.File;

/**
 * Description: 类的描述
 * Author: xch
 * Date: 2021/09/27 17:34
 * Version: 1.0 版本信息
 */
public class Work927
{
    public static void main(String[] args)
    {
        String S1 = "D:/Game";
        ShowFiles(S1);
        System.out.println("---------------");
        File SixthValue = new File("D:/Game");
        ShowFiles(SixthValue);
    }

    // 输出 指定文件夹中的所有内容(只要该文件夹的子文件和子目录)的绝对路径
    private static void ShowFiles(String Path)
    {
        File F1 = new File(Path);
        File[] List1 = F1.listFiles();
        for (int Index = 0; Index < List1.length; Index++)
        {
            System.out.println(List1[Index].getAbsolutePath());
        }
    }

    // 输出 指定文件夹中的所有内容(子目录、子目录里面的等等)的绝对路径
    private static void ShowFiles(File File)
    {
        File[] List2 = File.listFiles();
        if (List2 != null && List2.length > 0)
        {
            for (int Index = 0; Index < List2.length; Index++)
            {
                System.out.println(List2[Index].getAbsolutePath());
                if (List2[Index] != null)
                {
                    ShowFiles(List2[Index]);
                }
                else
                {
                    break;
                }
            }
        }
    }
}
