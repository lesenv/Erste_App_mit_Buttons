import os
from com.chaquo.python import Python

def getAbsPath():
    context = Python.getPlatform().getApplication()
    filesDir = context.getFilesDir().getAbsolutePath()

    absPath = os.path.join(filesDir, "app.py")
    return absPath

