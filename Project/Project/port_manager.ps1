# =====================================================
# Port 8080 Management Script for PDF Generator
# =====================================================

param(
    [string]$Action = "menu"
)

Write-Host "PDF Generator Port Management Script" -ForegroundColor Cyan
Write-Host "====================================" -ForegroundColor Cyan
Write-Host ""

# Function to check port 8080
function Check-Port8080 {
    Write-Host "Checking port 8080..." -ForegroundColor Yellow
    $netstat = netstat -ano | findstr :8080
    if ($netstat) {
        Write-Host $netstat
        # Extract PID
        $processId = ($netstat -split '\s+')[4]
        return $processId
    } else {
        Write-Host "No process found listening on port 8080." -ForegroundColor Green
        return $null
    }
}

# Function to stop process
function Stop-ProcessOnPort {
    param([string]$PID)
    Write-Host "Process ID $PID is using port 8080" -ForegroundColor Red
    Write-Host ""
    Write-Host "Process details:" -ForegroundColor Yellow
    tasklist /FI "PID eq $PID"
    Write-Host ""

    $confirm = Read-Host "Do you want to stop this process? (y/n)"
    if ($confirm -eq 'y' -or $confirm -eq 'Y') {
        Write-Host "Stopping process $PID..." -ForegroundColor Red
        taskkill /PID $PID /F
        if ($LASTEXITCODE -eq 0) {
            Write-Host "Process stopped successfully. Port 8080 should now be free." -ForegroundColor Green
        } else {
            Write-Host "Failed to stop process." -ForegroundColor Red
        }
    }
}

# Function to change port
function Change-Port {
    $propertiesFile = "src\main\resources\application.properties"

    Write-Host "Changing application port to 8089..." -ForegroundColor Yellow

    # Backup current properties
    if (Test-Path $propertiesFile) {
        Copy-Item $propertiesFile "$propertiesFile.backup" -Force
        Write-Host "Backup created: $propertiesFile.backup" -ForegroundColor Green
    }

    # Change port
    try {
        $content = Get-Content $propertiesFile -Raw
        $newContent = $content -replace 'server\.port=8080', 'server.port=8089'
        Set-Content $propertiesFile $newContent -Encoding UTF8
        Write-Host "Port changed to 8089 in application.properties" -ForegroundColor Green
        Write-Host "You can now run the application on port 8089." -ForegroundColor Green
    } catch {
        Write-Host "Error changing port: $($_.Exception.Message)" -ForegroundColor Red
    }
}

# Function to show current config
function Show-Config {
    $propertiesFile = "src\main\resources\application.properties"
    if (Test-Path $propertiesFile) {
        Write-Host "Current application.properties port configuration:" -ForegroundColor Yellow
        Get-Content $propertiesFile | Select-String "server.port"
    } else {
        Write-Host "application.properties file not found." -ForegroundColor Red
    }
}

# Main logic
switch ($Action) {
    "stop" {
        $pid = Check-Port8080
        if ($pid) {
            Stop-ProcessOnPort -PID $pid
        }
    }
    "change" {
        Change-Port
    }
    "check" {
        $pid = Check-Port8080
        if ($pid) {
            Write-Host "Process ID $pid is using port 8080" -ForegroundColor Red
            tasklist /FI "PID eq $pid"
        }
    }
    "config" {
        Show-Config
    }
    default {
        # Interactive menu
        $pid = Check-Port8080

        if ($pid) {
            Write-Host "Process ID $pid is using port 8080" -ForegroundColor Red
            Write-Host ""
            Write-Host "Choose an option:" -ForegroundColor Yellow
            Write-Host "1. Stop the process on port 8080"
            Write-Host "2. Change application port to 8089"
            Write-Host "3. Show current application.properties"
            Write-Host "4. Exit"
            Write-Host ""

            $choice = Read-Host "Enter your choice (1-4)"

            switch ($choice) {
                "1" { Stop-ProcessOnPort -PID $pid }
                "2" { Change-Port }
                "3" { Show-Config }
                "4" { Write-Host "Exiting..." -ForegroundColor Gray }
                default { Write-Host "Invalid choice." -ForegroundColor Red }
            }
        } else {
            Write-Host "Port 8080 is free." -ForegroundColor Green
            Write-Host ""
            Show-Config
        }
    }
}

Write-Host ""
Write-Host "Script completed." -ForegroundColor Gray