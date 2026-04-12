$ports = @(
    @{ Name = "Nacos"; Port = 8848 },
    @{ Name = "RabbitMQ AMQP"; Port = 5672 },
    @{ Name = "RabbitMQ Console"; Port = 15672 },
    @{ Name = "Redis"; Port = 6379 }
)

foreach ($item in $ports) {
    $result = Test-NetConnection 127.0.0.1 -Port $item.Port -WarningAction SilentlyContinue
    [PSCustomObject]@{
        Name = $item.Name
        Port = $item.Port
        Running = $result.TcpTestSucceeded
    }
}
