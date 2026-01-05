#ifndef COINANIMATIONTIMER_H
#define COINANIMATIONTIMER_H

#include <QObject>

class CoinAnimationTimer : public QObject
{
    Q_OBJECT
public:
    explicit CoinAnimationTimer(QObject *parent = nullptr);

signals:
};

#endif // COINANIMATIONTIMER_H
