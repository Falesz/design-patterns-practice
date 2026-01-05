#ifndef MAINWINDOW_H
#define MAINWINDOW_H

#include <QLabel>
#include <QMainWindow>

class MainWindow : public QMainWindow
{
    Q_OBJECT

    QLabel* coin1;
    QLabel* coin2;
    QLabel* coin3;

public:
    MainWindow(QWidget *parent = nullptr);

    void drawCoin(QLabel* coin);

    ~MainWindow();
};
#endif // MAINWINDOW_H
