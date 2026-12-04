{{- define "ubsblast.name" -}}
{{- .Chart.Name | trunc 63 | trimSuffix "-" }}
{{- end }}

{{- define "ubsblast.fullname" -}}
{{- if contains .Chart.Name .Release.Name }}
{{- .Release.Name | trunc 63 | trimSuffix "-" }}
{{- else }}
{{- printf "%s-%s" .Release.Name .Chart.Name | trunc 63 | trimSuffix "-" }}
{{- end }}
{{- end }}

{{- define "ubsblast.chart" -}}
{{- printf "%s-%s" .Chart.Name .Chart.Version | replace "+" "_" | trunc 63 | trimSuffix "-" }}
{{- end }}

{{- define "ubsblast.labels" -}}
helm.sh/chart: {{ include "ubsblast.chart" . }}
{{ include "ubsblast.selectorLabels" . }}
{{- if .Chart.AppVersion }}
app.kubernetes.io/version: {{ .Chart.AppVersion | quote }}
{{- end }}
app.kubernetes.io/managed-by: {{ .Release.Service }}
{{- end }}

{{- define "ubsblast.selectorLabels" -}}
app.kubernetes.io/name: {{ include "ubsblast.name" . }}
app.kubernetes.io/instance: {{ .Release.Name }}
{{- end }}

{{- define "ubsblast.serviceAccountName" -}}
{{- if .Values.serviceAccount.create }}
{{- default (include "ubsblast.fullname" .) .Values.serviceAccount.name }}
{{- else }}
{{- default "default" .Values.serviceAccount.name }}
{{- end }}
{{- end }}

{{- define "ubsblast.secretName" -}}
{{- if .Values.existingSecret }}
{{- .Values.existingSecret }}
{{- else }}
{{- include "ubsblast.fullname" . }}
{{- end }}
{{- end }}

{{/*
An env/secretEnv value as a quoted string. A values file hands an unquoted number to the template as
a float64, and `quote` prints one of a million or more in exponent form ("5.24288e+07"), which the app
rejects or misreads. Whole numbers are printed as integers; anything else is quoted as given.
*/}}
{{- define "ubsblast.envValue" -}}
{{- if and (kindIs "float64" .) (eq . (floor .)) -}}
{{- . | int64 | quote -}}
{{- else -}}
{{- . | quote -}}
{{- end -}}
{{- end }}
