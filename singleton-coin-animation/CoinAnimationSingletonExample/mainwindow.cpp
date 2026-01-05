#include "mainwindow.h"

#include <QApplication>
#include <QHBoxLayout>

MainWindow::MainWindow(QWidget *parent)
    : QMainWindow(parent)
{
    this->resize(800, 400);

    this->setCentralWidget(new QWidget(this));
    QHBoxLayout* mainLayout = new QHBoxLayout(this);

    this->coin1 = new QLabel();
    this->coin2 = new QLabel();
    this->coin3 = new QLabel();

    this->drawCoin(this->coin1);
    this->drawCoin(this->coin2);
    this->drawCoin(this->coin3);

    mainLayout->addWidget(this->coin1);
    mainLayout->addWidget(this->coin2);
    mainLayout->addWidget(this->coin3);

    CoinAnimationTimer* animationTimer = new CoinAnimationTimer();

    this->centralWidget()->setLayout(mainLayout);
}

void MainWindow::drawCoin(QLabel* coin)
{
    QPixmap pixmap(":/frames/coin_front.png");
    if (!pixmap.isNull()) {
        coin->setPixmap(pixmap);
        coin->setScaledContents(false);
        coin->setText("");
    } else {
        coin->setPixmap(QPixmap());
        coin->setText(QString::fromStdString("Coin not found"));
        coin->setFont(QFont(QApplication::font().family(), 18));
        coin->setAlignment(Qt::AlignCenter);
    }
}

MainWindow::~MainWindow() {}
